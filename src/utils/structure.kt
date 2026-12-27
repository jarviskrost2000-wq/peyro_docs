package utils

data class TrackedFile{
    name:String,
    mime:String,
    uri:Uri,
    thumbnail:Bitmap?,
    diskId:String,
}

data class Disk{
    name:String,
    uri:Uri,
}

val TrackedFilesList:List<TrackedFile> = listOf()
val TrackedDisksList:List<Disk> = listOf()

data class Tracked{
    files:List<TrackedFile>,
    disks:List<Disk>
}

data class task{
    id:String,
    version:String,
    url:String,
    name:String
}

enum class Event{
    UNSUPPORTED,
    FAILED,
}