package models

import utils.createDir
import utils.createFile
import utils.REGISTRY_PARENT
import java.io.File
import java.io.FileOutputStream
import java.io.FilInputStream
import java.io.IOException

suspend class Registry{
    fun checkIfExists(id:String)-> bool{
        val blob
        if(REGISTRY_PARENT.exists()){
            val file = File(REGISTRY_PARENT, "installedModel.jsonl")
            if (file.exists()){
                blob = file.readText()
            }
            else{return false}
        }
        for (b in blob){
            if (b["model_id"].contains(id)){
                return true
            }
            else {return false}
        }
        else{return false}
    }
    
    fun writeRegistry(id, version){
        val dir = createDir(
            parent=REGISTRY_PARENT,
            child="registry"
        )
        val file = createFile(
            parent=dir,
            child="installedModels.jsonl"
        )
        val d =
            """
            {
                "models": [{"model_id": ${id}, "version": ${version}}]
            }
            """.trimIndent()
        file.appendText(
            "\n $d"
        )
        
    }
}