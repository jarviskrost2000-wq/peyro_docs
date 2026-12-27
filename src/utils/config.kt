package utils

import andriod.content.Context
import java.io.File
import java.io.IOException
import java.io.FileInputStream
import java.io.FileOutputStream
import andriod.net.Uri
import utils.Event
import app.src.main.java.com.peyro-docs.app.MainActivity.showMessage

const val MODEL_DIR = "ai/models"
const val REGISTRY_PARENT = "${context.filesDir}/ai"
const val CATALOGUE_PARENT = "${context.filesDir}/ai"
const val CHUNKS_DIR = "chunks"

val onError = {(error?, event:Event)->
    val err = "$event \n $error"
    showMessage(err)
}

val onSuccess = {msg->
    showMessage(msg)
}

suspend fun createDir(parent, child){
    val dir = File(parent, child)
    if (!dir){
        dir.mkdirs()
    }
    return dir
}
    
suspend fun createFile(dir, filename){
    val file = File(dir, filename)
    file.createNewFile()
    return file
}
    
fun deleteFile(file){
    file.delete()
}
    
suspend fun downloadModel(file, totalbyte, stream){
    FileOutputStream(file).use{output->
        val buffer = ByteArray(8192)
        var downloadedbyte = 0L
        while(true){
            val bytesRead = stream.read(buffer)
            if(bytesRead == -1) break
            output.write(buffer, 0, bytesRead)
            downloadedbyte += bytesRead
            val progress if(totalbyte > 0){
                (downloadedbyte * 100)/totalbyte
            }else{-1}
        }
    }
}

suspend fun getModelDetails(id){
        val file = File(../models/assets, manifest.json)
        if(file.exists()){
            blob = file.readText()
            val version = blob["models"][id]["version"]
            val url = blob["models"][id]["download"]["url"]
            val name = blob["models"][id]["name"]
            return url, version, name
        }
}

suspend fun getTaskDetails(task){
    val file = File(../models/assets, manifest.json)
        if(file.exists()){
            blob = file.readText()
            val id1 = blob["tasks"][task]["base_model"]
            val id2 = blob["tasks"][task]["adapter"]
            val id:List<Strings> = listOf(id1, id2)
            return id
        }
}

suspend fun chunk(uri:Uri){
    val scope = withContext(Dispatchers.Default)
    scope.launch{
        
    }.join()
}