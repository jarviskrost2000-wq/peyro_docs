package services

import andriod.provider.DocumentContract
import utils.TrackedFile

fun delete(context:Context, file:TrackedFile){
    val uri = file.uri
    DocumentContract.deleteDocument(uri, context)
}

fun rename(context:Context, file:TrackedFile, name){
    val uri = file.uri
    DocumentContract.renameDocument(uri, name, context)
}

fun open(context:Context, file:TrackedFiles){
    
}

fun share(context:Content, file:TrackedFiles){
    
}