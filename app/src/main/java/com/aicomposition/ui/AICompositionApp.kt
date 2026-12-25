package com.aicomposition.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aicomposition.ui.camera.CameraScreen
import com.aicomposition.ui.gallery.PhotoAnalysisScreen

private enum class MainTab { HOME, CAMERA, GALLERY, HISTORY, SETTINGS }

@Composable
fun AICompositionApp() {
    var tab by remember { mutableStateOf(MainTab.HOME) }
    var selectedPhoto by remember { mutableStateOf<Uri?>(null) }
    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) { selectedPhoto = uri; tab = MainTab.GALLERY }
    }
    Scaffold(bottomBar = {
        NavigationBar {
            NavigationBarItem(tab == MainTab.HOME, { tab = MainTab.HOME }, { Icon(Icons.Default.Collections, null) }, label = { Text("首页") })
            NavigationBarItem(tab == MainTab.CAMERA, { tab = MainTab.CAMERA }, { Icon(Icons.Default.CameraAlt, null) }, label = { Text("拍摄") })
            NavigationBarItem(tab == MainTab.HISTORY, { tab = MainTab.HISTORY }, { Icon(Icons.Default.History, null) }, label = { Text("记录") })
            NavigationBarItem(tab == MainTab.SETTINGS, { tab = MainTab.SETTINGS }, { Icon(Icons.Default.Settings, null) }, label = { Text("设置") })
        }
    }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (tab) {
                MainTab.HOME -> HomeScreen(
                    onCamera = { tab = MainTab.CAMERA },
                    onGallery = { photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }
                )
                MainTab.CAMERA -> CameraScreen()
                MainTab.GALLERY -> PhotoAnalysisScreen(uri = selectedPhoto, onChooseAnother = {
                    photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                })
                MainTab.HISTORY -> SimplePage("分析记录", "完成照片分析后，记录功能将在后续阶段接入。")
                MainTab.SETTINGS -> SimplePage("设置", "后续将加入本地模型、云端模型、隐私和构图偏好设置。")
            }
        }
    }
}

@Composable
private fun HomeScreen(onCamera: () -> Unit, onGallery: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Text("AI构图", style = MaterialTheme.typography.headlineLarge)
            Text("让每一张照片，都有更好的构图。", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("开始创作", style = MaterialTheme.typography.titleLarge)
                    Text("实时拍摄获得构图辅助，或从相册选择已有照片进行分析。")
                    Button(onClick = onCamera, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Default.CameraAlt, null); Spacer(Modifier.width(8.dp)); Text("打开 AI 实时拍摄")
                    }
                    OutlinedButton(onClick = onGallery, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Default.Collections, null); Spacer(Modifier.width(8.dp)); Text("从相册选择照片")
                    }
                }
            }
        }
        item {
            Text("专业工具", style = MaterialTheme.typography.titleLarge)
            Text("三分法、黄金比例、水平校正、主体识别和智能裁剪将逐步加入。", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card { Column(Modifier.padding(16.dp)) {
                Text("AI 分析模式")
                Text("本地快速分析 + 云端深度理解", color = MaterialTheme.colorScheme.onSurfaceVariant)
            } }
        }
    }
}

@Composable
private fun SimplePage(title: String, description: String) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
