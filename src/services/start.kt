package services

// import context
import andriod.content.ContentResolver
import andriod.provider
import andriod.net.Uri
import utils.TrackedFile, Disk, mime, TrackedFilesList,
TrackedDisksList, Tracked

fun start()->Tracked{
    val scope = CoroutineScope(Dispatchers.IO)
    val d = scope.async{getDisks()}
    val disks = d.await()
    val f = scope.async{getFiles(disks)}
    val files = f.await()
    val tracked = Tracked(
        files=files,
        disks=disks,
    )
}

fun getDisks()->List<Disk>{
    val volumes = provider.MediaStore.getExternalVolumeNames(context)
    for volume in volumes{
        val uri:Uri = provider.MediaStore.File.getContentUri(volume)
        val d = Disk(
            name: volume,
            uri: uri
        )
        TrackedDisksList.add((d))
    }
    TrackedDisksList
}

fun getFiles(disks:List<Disk>)->List<TrackedFile>{
    val s = "${provider.MediaStore.Files.FileColumns.MIME_TYPE}"=?
    for disk in disks{
        val Dname = disk.name
        val Duri = disk.uri
        val cursor = ContentResolver.query(
            uri=Duri,
            projection=null,
            selection=s,
            selection_Args=mime,
            SortOrder=provider.MediaStore.Files.FileColumns.DATE_MODIFIED DESC
        )
        cursor?.use{
            val idColumn = it.getColumnIndexOrThrow(MediaStore.Files.FileColumns._ID)
            val nameColumn = it.getColumnIndexOrThrow(MediaStore.Files.FileColumns.DISPLAY_NAME)
            while (it.moveToNext()) {
                val id = it.getLong(idColumn)
                val name = it.getString(nameColumn)
                val fileUri = ContentUris.withAppendedId(uri, id)
        }
        val f = TrackedFile(
            name:name,
            mime:ContentResolver.getType(fileUri)
            uri:fileUri
            thumbnail:provider.DocumentContract.getDocumentThumbnail(
                uri=fileUri,
                size=200×200,
                context=context
            )
            diskId:Dname
        )
        TrackedFilesList.add((f))    
    }
    TrackedFilesList    
}