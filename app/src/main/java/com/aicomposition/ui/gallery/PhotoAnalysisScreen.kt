package com.aicomposition.ui.gallery

import android.net.Uri
import android.graphics.BitmapFactory
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun PhotoAnalysisScreen(uri: Uri?, onChooseAnother: () -> Unit) {
    val context = LocalContext.current
    var imageSize by remember(uri) { mutableStateOf<Pair<Int, Int>?>(null) }
    LaunchedEffect(uri) {
        imageSize = if (uri == null) null else withContext(Dispatchers.IO) {
            context.contentResolver.openInputStream(uri)?.use { stream ->
                val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                BitmapFactory.decodeStream(stream, null, options)
                if (options.outWidth > 0 && options.outHeight > 0) options.outWidth to options.outHeight else null
            }
        }
    }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("相册照片", style = MaterialTheme.typography.headlineMedium)
        if (uri == null) Text("选择一张已有照片，开始构图分析。") else Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("已选择照片", style = MaterialTheme.typography.titleMedium)
                Text(uri.lastPathSegment ?: "照片")
                imageSize?.let { Text("原始尺寸：${it.first} × ${it.second}") }
                Text("下一阶段将接入主体识别、构图评分和 AI 优化建议。")
            }
        }
        Button(onClick = onChooseAnother, modifier = Modifier.fillMaxWidth()) {
            Text(if (uri == null) "选择相册照片" else "更换照片")
        }
    }
}
