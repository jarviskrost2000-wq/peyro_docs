package services

import andriod.provider.DocumentContract
import utils.TrackedFile
import utils.onSuccess
import andriod.content.ContentResolver
import utils.getTaskDetails
import utils.getModelDetails
import utils.task
import utils.chunk
import models.Manager
import com.tom_roush.


fun delete(context:Context, file:TrackedFile){
    val scope = withContext(Dispatcher.IO)
    val uri = file.uri
    scope.launch{DocumentContract.deleteDocument(uri, context)}.join()
    withContext(Dispatchers.Main).launch{onSuccess("Deleted Successfully")}.join()
    
}

fun rename(context:Context, file:TrackedFile, name){
    val scope = withContext(Dispatchers.IO)
    val uri = file.uri
    scope.launch{DocumentContract.renameDocument(uri, name, context)}.join()
    withContext(Dispatchers.Main).launch{onSuccess("Renamed Successfully")}.join()
}

fun open(context:Context, file:TrackedFiles){
    val scope = withContext(Dispatchers.IO)
    scope.async{
        val stream = ContentResolver.fileInputStream(context, file.uri).use{stream->
            PDDocument.load(stream)
        }.await()
    }
}

fun share(context:Content, file:TrackedFiles){
    
}

suspend fun summarize(context:Context, file:TrackedFiles){
    val scope = CoroutineScope(Dispatchers.IO)
    scope.launch{
        val taskName = "summarization"
        val jobList:List<task>
        val ids:List<String> = getTaskDetails(taskName)
        for (id in ids){
            val url, version, name = getModelDetails(id)
            val job = task(
                id=id,
                url=url,
                version=version,
                name=name
            )
            jobList.append((job))
        }
        val manager = Manager()
        val isOk = manager.checker(jobList).await()
        if(isOk){
            chunk(file.uri)
            //run inference
            //save chunked summary
            //create pdf
        }
    }.join()
}

// extract text from images for pdf gen and others
suspend fun extract_text(context:Context, img:bytes){
    
}

suspend fun createDoc(){
    
}