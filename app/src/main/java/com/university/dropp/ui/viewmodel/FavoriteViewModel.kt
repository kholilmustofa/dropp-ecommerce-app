package com.university.dropp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.university.dropp.data.model.FavoriteItem
import com.university.dropp.data.repository.FavoriteRepository
import kotlinx.coroutines.launch

class FavoriteViewModel : ViewModel() {
    private val repository = FavoriteRepository()

    private val _favorites = MutableLiveData<List<FavoriteItem>>()
    val favorites: LiveData<List<FavoriteItem>> = _favorites

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _isFavorite = MutableLiveData<Boolean>()
    val isFavorite: LiveData<Boolean> = _isFavorite

    fun loadFavorites() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            repository.getUserFavorites().fold(
                onSuccess = { favoritesList ->
                    _favorites.value = favoritesList
                    _loading.value = false
                },
                onFailure = { exception ->
                    _error.value = exception.message
                    _loading.value = false
                }
            )
        }
    }

    fun addToFavorites(productId: String) {
        viewModelScope.launch {
            repository.addToFavorites(productId).fold(
                onSuccess = {
                    _isFavorite.value = true
                    loadFavorites() // Refresh list
                },
                onFailure = { exception ->
                    _error.value = exception.message
                }
            )
        }
    }

    fun removeFromFavorites(productId: String) {
        viewModelScope.launch {
            repository.removeFromFavorites(productId).fold(
                onSuccess = {
                    _isFavorite.value = false
                    loadFavorites() // Refresh list
                },
                onFailure = { exception ->
                    _error.value = exception.message
                }
            )
        }
    }

    fun checkIsFavorite(productId: String) {
        viewModelScope.launch {
            repository.isFavorite(productId).fold(
                onSuccess = { isFav ->
                    _isFavorite.value = isFav
                },
                onFailure = { exception ->
                    _error.value = exception.message
                }
            )
        }
    }

    fun toggleFavorite(productId: String) {
        if (_isFavorite.value == true) {
            removeFromFavorites(productId)
        } else {
            addToFavorites(productId)
        }
    }

    fun clearAllFavorites() {
        viewModelScope.launch {
            _loading.value = true
            repository.clearAllFavorites().fold(
                onSuccess = {
                    loadFavorites() // Refresh to show empty list
                },
                onFailure = { exception ->
                    _error.value = exception.message
                    _loading.value = false
                }
            )
        }
    }
}
