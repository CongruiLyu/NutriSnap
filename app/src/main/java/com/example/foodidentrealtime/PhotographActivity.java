package com.example.foodidentrealtime;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.foodidentrealtime.FoodClassification.FoodDatabase;
import com.example.foodidentrealtime.FoodClassification.FoodRecord;
import com.example.foodidentrealtime.RecognizeToolclass.ImageUtils;

import org.pytorch.IValue;
import org.pytorch.Module;
import org.pytorch.Tensor;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PhotographActivity extends AppCompatActivity {
    private static final String TAG = "PhotographActivity";
    private static final int REQUEST_CODE_PERMISSIONS = 10;
    private static final String[] REQUIRED_PERMISSIONS = new String[]{Manifest.permission.CAMERA};

    private ImageView imageView;
    private TextView textView;
    private Button buttonTakePhoto, buttonSelectImage, buttonRecord, buttonViewDetails;
    private ExecutorService executorService;
    private Module module;
    private String[] classLabels;

    private FoodDatabase foodDatabase;

    // 用于存储最后的分类结果索引
    private int lastClassIndex = -1;

    private String[] foodNameList = {
            "酸菜","炒饭","蛋花汤","糖醋里脊","早餐卷","粥","西葫芦大豆汤","青椒鸡丁","馄饨","炒肉芹菜","南瓜泥","腌菜/泡菜","白菜豆腐","蛋饺","玉米炒虾","酸菜","炒火腿","青椒炒牛肉","烤鸭","红烧带鱼","肉丸","红烧鸡腿","脆皮鳕鱼棒","肉酱意大利面","熏鱼","腌鱿鱼","青椒猪肉","烤鸭","炒豆腐","炒土豆丝","腌萝卜","火腿披萨","紫甘蓝","粥","麻辣豆腐","红烧秋葵蘑菇","红糖馒头","豆沙包","新鲜水果沙拉","炒扁豆","红糖蛋糕","青椒炒猪肉片","芹菜炒黄豆芽","蘑菇披萨","豆腐","炒猪肝","炒茄子","炒肉生菜","醋粉丝","青椒炖豆腐","牛排//蜜枣运动饮料","炒金针菇花菜","牛排","包菜粉丝","猪肉包","白菜粉丝","烤鸭肉","蛋饼","海带蛋汤","椒盐鸡","炸鸡翅","糖醋鸡胸","洋葱炒蛋","酸辣土豆丝","干锅土豆片","烤肉蘑菇","土豆","蛋汤","炒时令蔬菜","梅花花生","面条","炒蘑菇片","风干牛肉","蒸包子","宫保鸡丁","海带汤","海鲜面","鸡蛋","皮蛋豆腐","葱花包子","煮花菜","大肉丸","蟹黄","蛋糕","炒花菜","奶油夹心蒸包","豆芽","家常炒豆腐","炒虾仁","菌菇炒肉","麻辣鸡块","红烧土豆","土豆香肠","炒豆","炒糯米团","小米粥","炒绿豆炒蘑菇","蔬菜包","煎饺","腌鸡爪","香肠","腌菜烤肉","炒鸡肉青豆","炒豆芽","芹菜豆腐","白菜","糖拌番茄","冰茶","猪排","烤鸡","炒面","腌绿豆","台湾米卷","红烧金针菇","花生","炒酱菜炒黄豆","炸薯条","菲力牛排","花菜","米酒汤","蒸白蟹","香蕉牛奶蛋糕","西红柿炒蛋","菠萝披萨","蒜泥肉丝","米饭","腌牛肉","炸鲤鱼","水果披萨","炸比目鱼","番茄汤","蒸蛋","黑米粥","香辣鸭","混合绿豆芽","月饼","洋葱圈","日式豆腐","炒西葫芦","烤牛肉洋葱","香蕉","绿叶蔬菜蘑菇","蒸全麦","花生奶","玉米","炸虾","煮鸡蛋","海带沙拉","烤鸡翅","沙拉","炸蘑菇","炸土豆片","香肠","油条（半份）","海鲜饭","鸡丝汤","凉拌粉丝","红烧茄子","红烧排骨","鸡块","牛肉干饭","炖面条","烤猪肋排","番茄","蒸鸡辣酱","奥尔良鸡翅","蒜蓉面包","特别鸡块","蒸黄花鱼","经典披萨","啤酒鸭","莲藕片","土豆牛肉","腌黄瓜","洋葱烤里脊","鸡肉酱面","炸土豆","甜薯乐乐","烤虾","炸鸡排","菲力意面","炸花菜胡萝卜","西葫芦","玉米包子","奶奶的腌芥菜","至尊披萨","椰子奶昔","凉拌黄瓜","酸菜炒鱿鱼","炒苦瓜","炸鸡翅根","凉拌豆类","鸭腿","糖醋排骨","重庆风味红烧血肠","凉拌豆腐","南瓜粥","蒸猪肉饺子","豆浆","熟虾","红烧猪肉","炸秋葵","蘑菇沙拉","炒四季豆","千层豆腐","葱油面","包菜米线","酸菜辣椒炖鱼","蒸蛋肉末","炒酸菜","麸皮","自制腐竹","苹果","红枣南瓜","蛋挞","炒生菜","糖醋鸡块","炒蛋豆类","爆米花鸡","煮卷心菜","炸鸡胗"

    };
    private String[] foodCalorieList = {
            "20 千卡/100g",
            "151 千卡/100g",
            "30 千卡/100g",
            "209 千卡/100g",
            "200 千卡/100g",
            "46 千卡/100g",
            "50 千卡/100g",
            "120 千卡/100g",
            "120 千卡/100g",
            "100 千卡/100g",
            "40 千卡/100g",
            "20 千卡/100g",
            "50 千卡/100g",
            "200 千卡/100g",
            "150 千卡/100g",
            "250 千卡/100g",
            "150 千卡/100g",
            "240 千卡/100g",
            "180 千卡/100g",
            "250 千卡/100g",
            "200 千卡/100g",
            "220 千卡/100g",
            "150 千卡/100g",
            "200 千卡/100g",
            "80 千卡/100g",
            "150 千卡/100g",
            "100 千卡/100g",
            "120 千卡/100g",
            "20 千卡/100g",
            "250 千卡/100g",
            "25 千卡/100g",
            "150 千卡/100g",
            "100 千卡/100g",
            "230 千卡/100g",
            "250 千卡/100g",
            "50 千卡/100g",
            "80 千卡/100g",
            "350 千卡/100g",
            "150 千卡/100g",
            "70 千卡/100g",
            "220 千卡/100g",
            "81 千卡/100g",
            "180 千卡/100g",
            "120 千卡/100g",
            "100 千卡/100g",
            "100 千卡/100g",
            "100 千卡/100g",
            "250 千卡/100g",
            "80 千卡/100g",
            "90 千卡/100g",
            "250 千卡/100g",
            "70 千卡/100g",
            "240 千卡/100g",
            "200 千卡/100g",
            "30 千卡/100g",
            "250 千卡/100g",
            "290 千卡/100g",
            "180 千卡/100g",
            "150 千卡/100g",
            "120 千卡/100g",
            "150 千卡/100g",
            "200 千卡/100g",
            "76 千卡/100g",
            "30 千卡/100g",
            "50 千卡/100g",
            "570 千卡/100g",
            "138 千卡/100g",
            "80 千卡/100g",
            "250 千卡/100g",
            "250 千卡/100g",
            "143 千卡/100g",
            "100 千卡/100g",
            "250 千卡/100g",
            "30 千卡/100g",
            "250 千卡/100g",
            "350 千卡/100g",
            "80 千卡/100g",
            "300 千卡/100g",
            "25 千卡/100g",
            "100 千卡/100g",
            "120 千卡/100g",
            "150 千卡/100g",
            "250 千卡/100g",
            "150 千卡/100g",
            "200 千卡/100g",
            "200 千卡/100g",
            "46 千卡/100g",
            "100 千卡/100g",
            "200 千卡/100g",
            "220 千卡/100g",
            "150 千卡/100g",
            "250 千卡/100g",
            "80 千卡/100g",
            "15 千卡/100g",
            "50 千卡/100g",
            "30 千卡/100g",
            "250 千卡/100g",
            "200 千卡/100g",
            "200 千卡/100g",
            "80 千卡/100g",
            "80 千卡/100g",
            "100 千卡/100g",
            "290 千卡/100g",
            "250 千卡/100g",
            "30 千卡/100g",
            "50 千卡/100g",
            "90 千卡/100g",
            "300 千卡/100g",
            "84 千卡/100g",
            "220 千卡/100g",
            "150 千卡/100g",
            "116 千卡/100g",
            "250 千卡/100g",
            "200 千卡/100g",
            "220 千卡/100g",
            "200 千卡/100g",
            "30 千卡/100g",
            "61 千卡/100g",
            "50 千卡/100g",
            "250 千卡/100g",
            "80 千卡/100g",
            "400 千卡/100g",
            "150 千卡/100g",
            "81 千卡/100g",
            "80 千卡/100g",
            "200 千卡/100g",
            "91 千卡/100g",
            "50 千卡/100g",
            "200 千卡/100g",
            "150 千卡/100g",
            "106 千卡/100g",
            "200 千卡/100g",
            "143 千卡/100g",
            "30 千卡/100g",
            "250 千卡/100g",
            "50 千卡/100g",
            "150 千卡/100g",
            "150 千卡/100g",
            "220 千卡/100g",
            "150 千卡/100g",
            "100 千卡/100g",
            "120 千卡/100g",
            "200 千卡/100g",
            "116 千卡/100g",
            "150 千卡/100g",
            "250 千卡/100g",
            "200 千卡/100g",
            "150 千卡/100g",
            "210 千卡/100g",
            "50 千卡/100g",
            "150 千卡/100g",
            "312 千卡/100g",
            "300 千卡/100g",
            "220 千卡/100g",
            "150 千卡/100g",
            "30 千卡/100g",
            "100 千卡/100g",
            "120 千卡/100g",
            "200 千卡/100g",
            "250 千卡/100g",
            "200 千卡/100g",
            "150 千卡/100g",
            "250 千卡/100g",
            "18 千卡/100g",
            "150 千卡/100g",
            "220 千卡/100g",
            "350 千卡/100g",
            "250 千卡/100g",
            "120 千卡/100g",
            "250 千卡/100g",
            "220 千卡/100g",
            "70 千卡/100g",
            "150 千卡/100g",
            "20 千卡/100g",
            "180 千卡/100g",
            "200 千卡/100g",
            "312 千卡/100g",
            "120 千卡/100g",
            "120 千卡/100g",
            "300 千卡/100g",
            "200 千卡/100g",
            "150 千卡/100g",
            "20 千卡/100g",
            "300 千卡/100g",
            "150 千卡/100g",
            "20 千卡/100g",
            "100 千卡/100g",
            "50 千卡/100g",
            "290 千卡/100g",
            "80 千卡/100g",
            "240 千卡/100g",
            "200 千卡/100g",
            "250 千卡/100g",
            "80 千卡/100g",
            "40 千卡/100g",
            "220 千卡/100g",
            "30 千卡/100g",
            "120 千卡/100g",
            "300 千卡/100g",
            "150 千卡/100g",
            "50 千卡/100g",
            "80 千卡/100g",
            "100 千卡/100g",
            "200 千卡/100g",
            "150 千卡/100g",
            "120 千卡/100g",
            "150 千卡/100g",
            "50 千卡/100g",
            "216 千卡/100g",
            "500 千卡/100g",
            "52 千卡/100g",
            "100 千卡/100g",
            "310 千卡/100g",
            "30 千卡/100g",
            "250 千卡/100g",
            "150 千卡/100g",
            "250 千卡/100g",
            "20 千卡/100g",
            "250 千卡/100g",
            "27 千卡/100g",
            "253 千卡/100g"

    };
    // ActivityResultLaunchers 用于处理拍照和选择图片的结果
    private ActivityResultLauncher<Intent> takePhotoLauncher;
    private ActivityResultLauncher<Intent> selectImageLauncher;


//底部导航栏的变量
    private ImageView homepageview;
    private ImageView photographview;
    private ImageView recognizeview;
    private ImageView notepadview;
    private ImageView mineview;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_photograph);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        // 初始化数据库
        foodDatabase = FoodDatabase.getDatabase(this);

        // 初始化视图
        imageView = findViewById(R.id.image);
        textView = findViewById(R.id.text);
        buttonTakePhoto = findViewById(R.id.button_take_photo);
        buttonSelectImage = findViewById(R.id.button_select_image);
        buttonRecord = findViewById(R.id.button_take_photo2);
        buttonViewDetails = findViewById(R.id.button_select_image2);

        // 加载类别标签
        loadLabels();

        // 加载 PyTorch 模型
        try {
            module = Module.load(assetFilePath(this, "model_scripted.pt")); // 传递上下文参数
        } catch (Exception e) {
            Log.e(TAG, "Error loading model", e);
            Toast.makeText(this, "模型加载失败", Toast.LENGTH_SHORT).show();
            finish();
        }

        // 检查摄像头权限
        if (allPermissionsGranted()) {
            // 权限已授予
        } else {
            ActivityCompat.requestPermissions(this, REQUIRED_PERMISSIONS, REQUEST_CODE_PERMISSIONS);
        }

        executorService = Executors.newSingleThreadExecutor();

        // 初始化 ActivityResultLaunchers
        initializeActivityResultLaunchers();

        // 设置按钮点击事件
        buttonTakePhoto.setOnClickListener(v -> openCamera());
        buttonSelectImage.setOnClickListener(v -> openGallery());
        buttonRecord.setOnClickListener(v -> recordFood());
        buttonViewDetails.setOnClickListener(v -> viewFoodDetail());





//1这是为底部导航栏设置的代码
        //设置跳转页面，从拍照页面跳转到首页
        homepageview=findViewById(R.id.iv_homepage);
        homepageview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(PhotographActivity.this,MainActivity.class);
                startActivity(intent);
            }
        });

        /*
        photographview=findViewById(R.id.iv_photograph);
        photographview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(PhotographActivity.this,PhotographActivity.class);
                startActivity(intent);
            }
        });*/
        //---
        //设置跳转页面，从拍照页面跳转到识别
        recognizeview=findViewById(R.id.iv_recognize);
        recognizeview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(PhotographActivity.this, RecognizeActivity.class);
                startActivity(intent);
            }
        });
        //设置跳转页面，从拍照页面跳转到记录
        notepadview=findViewById(R.id.iv_notepad);
        notepadview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(PhotographActivity.this, NotepadActivity.class);
                startActivity(intent);
            }
        });
        //设置跳转页面，从拍照页面跳转到我的
        mineview=findViewById(R.id.iv_mine);
        mineview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(PhotographActivity.this, MineActivity.class);
                startActivity(intent);
            }
        });
//1---


    }

    /**
     * 初始化 ActivityResultLaunchers
     */
    private void initializeActivityResultLaunchers() {
        // 拍照结果处理
        takePhotoLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Bundle extras = result.getData().getExtras();
                        Bitmap bitmap = (Bitmap) extras.get("data");
                        if (bitmap != null) {
                            imageView.setImageBitmap(bitmap);
                            classifyImage(bitmap);
                        }
                    }
                }
        );

        // 选择图片结果处理
        selectImageLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri selectedImageUri = result.getData().getData();
                        try {
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedImageUri);
                            imageView.setImageBitmap(bitmap);
                            classifyImage(bitmap);
                        } catch (IOException e) {
                            Log.e(TAG, "Error loading selected image", e);
                            Toast.makeText(this, "无法加载选择的图片", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );
    }

    /**
     * 打开相机进行拍照
     */
    private void openCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            takePhotoLauncher.launch(takePictureIntent);
        } else {
            Toast.makeText(this, "无法启动相机", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 打开图库选择图片
     */
    private void openGallery() {
        Intent pickPhoto = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        selectImageLauncher.launch(pickPhoto);
    }

    /**
     * 加载类别标签
     */
    private void loadLabels() {
        try {
            InputStream is = getAssets().open("labels.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            int count = 0;
            // 先计算行数
            while ((line = reader.readLine()) != null) {
                count++;
            }
            is.close();

            // 重新打开
            is = getAssets().open("labels.txt");
            reader = new BufferedReader(new InputStreamReader(is));
            classLabels = new String[count];
            int index = 0;
            while ((line = reader.readLine()) != null) {
                classLabels[index++] = line.trim();
            }
            is.close();
        } catch (Exception e) {
            Log.e(TAG, "Error loading labels", e);
            Toast.makeText(this, "标签加载失败", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    /**
     * 检查所有必要的权限是否已授予
     */
    private boolean allPermissionsGranted() {
        for (String permission : REQUIRED_PERMISSIONS) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED)
                return false;
        }
        return true;
    }

    /**
     * 将 assets 中的文件复制到内部存储并返回其路径
     */
    public static String assetFilePath(Context context, String assetName) throws IOException {
        File file = new File(context.getFilesDir(), assetName);
        if (file.exists() && file.length() > 0) {
            return file.getAbsolutePath();
        }

        try (InputStream is = context.getAssets().open(assetName)) {
            try (OutputStream os = new FileOutputStream(file)) {
                byte[] buffer = new byte[4 * 1024];
                int read;
                while ((read = is.read(buffer)) != -1) {
                    os.write(buffer, 0, read);
                }
                os.flush();
            }
            return file.getAbsolutePath();
        }
    }

    /**
     * 将 Bitmap 转换为浮点数组
     */
    private float[] bitmapToFloatArray(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int channels = 3; // RGB
        float[] floatValues = new float[width * height * channels];
        int[] intValues = new int[width * height];
        bitmap.getPixels(intValues, 0, width, 0, 0, width, height);

        for (int i = 0; i < intValues.length; i++) {
            int val = intValues[i];
            // 将RGB值转换为0-1范围的浮点数
            floatValues[i * 3] = ((val >> 16) & 0xFF) / 255.0f; // R
            floatValues[i * 3 + 1] = ((val >> 8) & 0xFF) / 255.0f; // G
            floatValues[i * 3 + 2] = (val & 0xFF) / 255.0f; // B
        }

        return floatValues;
    }

    /**
     * 自定义 Softmax 函数
     */
    private float[] softmax(float[] scores) {
        float max = Float.NEGATIVE_INFINITY;
        for (float score : scores) {
            if (score > max) max = score;
        }
        float sum = 0.0f;
        float[] exps = new float[scores.length];
        for (int i = 0; i < scores.length; i++) {
            exps[i] = (float) Math.exp(scores[i] - max); // 减去最大值防止指数爆炸
            sum += exps[i];
        }
        for (int i = 0; i < exps.length; i++) {
            exps[i] /= sum; // 归一化
        }
        return exps;
    }

    /**
     * 对 Bitmap 进行分类
     */
    private String classifyImage(Bitmap bitmap) {
        if (bitmap == null) return "未知";

        // 预处理 Bitmap
        Bitmap resizedBitmap = resizeBitmap(bitmap, 640, 640);
        float[] floatValues = bitmapToFloatArray(resizedBitmap);

        // 创建 Tensor（注意 PyTorch expects the input as [C, H, W]）
        Tensor inputTensor = Tensor.fromBlob(floatValues, new long[]{1, 3, 640, 640});

        // 模型推理
        Tensor outputTensor = module.forward(IValue.from(inputTensor)).toTensor();


        float[] scores = outputTensor.getDataAsFloatArray();

        // 应用 Softmax 函数获取概率分布
        float[] probabilities = softmax(scores);

        // 获取最大得分的索引
        int maxIdx = 0;
        float maxScore = probabilities[0];
        for (int i = 1; i < probabilities.length; i++) {
            if (probabilities[i] > maxScore) {
                maxScore = probabilities[i];
                maxIdx = i;
            }
        }

        // 更新 UI
        final String predictionResult = classLabels[maxIdx];
        int finalMaxIdx = maxIdx;
        runOnUiThread(() -> {
            textView.setText("推理结果：" + predictionResult);
            textView.setVisibility(View.VISIBLE); // 设置 TextView 可见
            lastClassIndex = finalMaxIdx; // 保存最后的分类索引
        });

        return classLabels[maxIdx];
    }

    /**
     * 将 Bitmap 调整为指定大小
     */
    private Bitmap resizeBitmap(Bitmap originalBitmap, int targetWidth, int targetHeight) {
        return Bitmap.createScaledBitmap(originalBitmap, targetWidth, targetHeight, false);
    }

    /**
     * 获取食物索引
     */
    private int getFoodIndex(String foodName) {
        for (int i = 0; i < foodNameList.length; i++) {
            if (foodNameList[i].equals(foodName)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 获取热量值
     */
    private float getCalorieValue(String calorieString) {
        try {
            String numberStr = calorieString.split(" ")[0];
            return Float.parseFloat(numberStr);
        } catch (Exception e) {
            e.printStackTrace();
            return 0f;
        }
    }

    /**
     * 记录食物
     */
    private void recordFood() {
        String predictionText = textView.getText().toString();
        String foodName = extractFoodNameFromText(predictionText);

        if (foodName.isEmpty() || lastClassIndex == -1) {
            Toast.makeText(this, "请先进行食物识别", Toast.LENGTH_SHORT).show();
            return;
        }

        // 获取食物索引
        int index = getFoodIndex(foodName);
        if (index == -1) {
            Toast.makeText(this, "未识别到食物信息", Toast.LENGTH_SHORT).show();
            return;
        }

        // 获取热量值
        float calorie = getCalorieValue(foodCalorieList[index]);

        // 获取当前日期
        String currentDate = new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault()).format(new Date());

        // 创建 FoodRecord 对象
        FoodRecord foodRecord = new FoodRecord(foodName, calorie, currentDate);

        // 插入到数据库
        executorService.execute(() -> {
            foodDatabase.foodRecordDao().insert(foodRecord);
            runOnUiThread(() -> Toast.makeText(this, "记录已保存", Toast.LENGTH_SHORT).show());
        });
    }

    /**
     * 查看食物详细信息
     */
    private void viewFoodDetail() {
        String predictionText = textView.getText().toString();
        String foodName = extractFoodNameFromText(predictionText);

        if (foodName.isEmpty() || lastClassIndex == -1) {
            Toast.makeText(this, "请先进行食物识别", Toast.LENGTH_SHORT).show();
            return;
        }

        // 获取食物索引
        int index = getFoodIndex(foodName);
        if (index == -1) {
            Toast.makeText(this, "未识别到食物信息", Toast.LENGTH_SHORT).show();
            return;
        }

        // 跳转到 FoodDetailActivity，传递食物索引
        Intent intent = new Intent(PhotographActivity.this, FoodDetailActivity.class);
        intent.putExtra("foodIndex", index);
        startActivity(intent);
    }

    /**
     * 从 "推理结果：xxx" 提取 "xxx"
     */
    private String extractFoodNameFromText(String text) {
        if (text.startsWith("推理结果：")) {
            return text.substring("推理结果：".length()).trim();
        }
        return "";
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }

    /**
     * 处理权限请求结果
     */
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE_PERMISSIONS) {
            if (allPermissionsGranted()) {
                // 权限已授予，可以执行相关操作
                Toast.makeText(this, "权限已授予", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "用户未授予所有权限。",
                        Toast.LENGTH_SHORT).show();
                finish();
            }
        }
    }
}
