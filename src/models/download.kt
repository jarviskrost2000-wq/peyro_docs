package models

import okhttp3.OkHttpClient
import okhttp3.Request
import utils.onError
import utils.onSuccess
import utils.Storage, MODEL_DIR

suspend class Downloader(private val context:Context){
    init{
        val client = OkHttpClient()
    }
    
    fun request(url, token){
        val request = Request.Builder()
            .url(${url})
            .addHeader(
                "Authorization",
                "Bearer ${token}"
            )
            .addHeader(
                "Accept",
                "application/octet-stream"
            )
            .get()
            .build()
    }
    
    fun execute(request, name){
        client .newCall(request).enqueue(object:Callback{
            overrife fun onFailure(
                call:Call,
                e:IOException
            ){
                onError(e.message?)
            }
            
            override fun onResponse(
                call:Call,
                res:Response
            ){
                res.use{
                    if(it.successful){
                        val body = it.body?
                        if(blob == null or !blob){
                            onError()
                        }
                        val totalbyte = body.contentLength()
                        val blob = body.byteStream()
                        blob.use{stream->
                            val dir1 = createDir(
                                parent=context.fileDir,
                                child=MODEL_DIR
                            )
                            val dir2 = createDir(
                                parent=dir1,
                                child=baseModel
                            )
                            val file = createFile(
                                dir=dir2,
                                filename=name
                            )
                            downloadModel(file, totalbyte, stream)
                        }
                        
                        
                    }
                }
            }
            onSuccess()
        })
    }
}