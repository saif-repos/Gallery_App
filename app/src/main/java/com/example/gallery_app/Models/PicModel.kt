package com.example.gallery_app.Models

import android.net.Uri
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PicModel(
    val id: Long,
    val name: String,
    val uri: Uri
) : Parcelable