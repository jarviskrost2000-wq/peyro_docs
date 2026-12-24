package models

import utils.createDir
import utils.createFile
import utils.REGISTRY_PARENT
import java.io.File
import java.io.FileOutputStream
import java.io.FilInputStream
import java.io.IOException

class Registry{
    fun checkIfExists(id:List<String>)-> bool{
        val blob
        if(REGISTRY_PARENT.exists()){
            val file = File(REGISTRY_PARENT, "installedModel.jsonl")
            if (file){
                blob = file.readText()
            }
            else{return false}
        }
        for b in blob{
            if (!id.all{i-> i == b["model_id"]}){
                return false
            }
            else {return true}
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