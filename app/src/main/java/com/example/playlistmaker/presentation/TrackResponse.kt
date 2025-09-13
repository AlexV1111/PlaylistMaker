package com.example.playlistmaker.presentation

import com.example.playlistmaker.domain.entity.Track

class TrackResponse(
    val resultCount: Int,
    val results: List<Track>
)