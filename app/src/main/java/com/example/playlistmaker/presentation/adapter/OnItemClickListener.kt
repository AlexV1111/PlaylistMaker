package com.example.playlistmaker.presentation.adapter

import com.example.playlistmaker.domain.entity.Track

fun interface OnItemClickListener {
    fun onItemClick(track: Track)
}