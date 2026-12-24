package utils

import andriod.content.Context
import java.io.File
import java.io.IOException
import java.io.FileInputStream
import java.io.FileOutputStream

const val BASE_MODEL_REPO = 
const val SUM_ADAPTER_REPO = 
const val TXT-X_ADAPTER_REPO = 
const val RA_ADAPTER_REPO =
const val MODEL_DIR = "ai/models"
const val REGISTRY_PARENT = "${context.filesDir}/ai"
const val CATALOGUE_PARENT = "${context.filesDir}/ai"
const val CHUNKS_DIR = "chunks"

val onError = {error?->
    //handles error
}

val onSuccess = {res?->
    //handles success
}

fun createDir(parent, child){
    val dir = File(parent, child)
    if (!dir){
        dir.mkdirs()
    }
    return dir
}
    
fun createFile(dir, filename){
    val file = File(dir, filename)
    file.createNewFile()
    return file
}
    
fun deleteFile(file){
    file.delete()
}
    
fun downloadModel(file, totalbyte, stream){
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