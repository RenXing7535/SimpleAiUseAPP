package com.g375h3ll.simpleai

import android.content.pm.ActivityInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.g375h3ll.simpleai.ui.theme.SimpleAITheme
import androidx.compose.foundation.layout.*
import com.g375h3ll.simpleai.ui.theme.WorkScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        enableEdgeToEdge()
        setContent {
            SimpleAITheme {
                Row {
                    MainColumn(modifier = Modifier.weight(0.2f))
                    ChatScreen(modifier = Modifier.weight(0.4f))
                    WorkScreen(modifier = Modifier.weight(0.4f))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = name, modifier = modifier)
}

@Composable
fun ProList(projectName: String) {
    Button(
        onClick = {},
        modifier = Modifier
            .width(110.dp)
            .height(40.dp)
    ) {
        Text(projectName, fontSize = 10.sp)
    }
}

@Composable
fun MainColumn(modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .border(
                border = BorderStroke(2.dp, Color.Black), // 添加黑色边框
                shape = androidx.compose.foundation.shape.RoundedCornerShape(4.dp) // 可选：添加圆角
            )
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Greeting(name = "用户名")
            ProList("早饭吃什么")
            ProList("数学作业")
            ProList("语文作业")
            ProList("英语作业")
            ProList("P图")
        }
    }
}


@Composable
fun WorkScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.LightGray.copy(alpha = 0.2f)),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text("工作界面", fontSize = 20.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMainColumn() {
    SimpleAITheme {
        MainColumn()
    }
}
//@Composable
//fun UserNameLabel(){
////    var text by remember { mutableStateOf("") }  // 保存输入内容
//    var text = "用户名"
//    OutlinedTextField(
//        value = text,               // 绑定变量
//        onValueChange = {},  // 用户输入时更新变量
////        label = { Text("用户名", fontSize = 10.sp) }   // 提示标签
//        modifier = Modifier.width(110.dp).height(40.dp)
//    )
//}

//@Composable
//fun GreetingPreview() {
//    SimpleAITheme {
//        Greeting("Android")
//    }
//}
