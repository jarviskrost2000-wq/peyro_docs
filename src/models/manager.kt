package models

import models.Downloader
import models.Registry
import utils.task

//when the manager object is created it will run on dispatchers.io
suspend class Manager{
    //check if model exist in user device else download
    fun checker(data:List<task>){
        val scope = CoroutineScope(Dispatchers.IO)
        scope.async{
            val registry = Registry()
            val downloader = Downloader
            for(d in data){
                val id = d.id
                val version = d.version
                val url = d.url
                val name = d.name
                val exits = registry.checkIfExists(id=id, version=version)
                if(!exists){
                    val request = downloader.request(url=url, token)
                    downloader.execute(request, name)
                    registry.writeRegistry(id, version)
                }
            }   
            return true               
        }
    }
    
    fun runtime()
}