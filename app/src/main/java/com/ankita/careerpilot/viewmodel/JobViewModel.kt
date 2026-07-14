package com.ankita.careerpilot.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ankita.careerpilot.model.Job
import com.ankita.careerpilot.repository.JobRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class JobViewModel(
    private val repository: JobRepository = JobRepository()
) : ViewModel() {

    private val _jobs = MutableStateFlow<List<Job>>(emptyList())
    val jobs: StateFlow<List<Job>> = _jobs.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        observeJobs()
    }

    private fun observeJobs() {

        viewModelScope.launch {

            _isLoading.value = true

            try {

                repository.getJobs().collect { jobList ->

                    _jobs.value = jobList

                }

            } catch (e: Exception) {

                _error.value = e.message

            } finally {

                _isLoading.value = false

            }
        }

    }

    fun addJob(job: Job) {

        viewModelScope.launch {

            _isLoading.value = true

            repository
                .addJob(job)
                .onFailure {

                    _error.value = it.message

                }

            _isLoading.value = false

        }

    }

    fun updateJob(job: Job) {

        viewModelScope.launch {

            _isLoading.value = true

            repository
                .updateJob(job)
                .onFailure {

                    _error.value = it.message

                }

            _isLoading.value = false

        }

    }

    fun deleteJob(jobId: String) {

        viewModelScope.launch {

            _isLoading.value = true

            repository
                .deleteJob(jobId)
                .onFailure {

                    _error.value = it.message

                }

            _isLoading.value = false

        }

    }
    suspend fun getJob(jobId: String): Job? {

        return repository
            .getJob(jobId)
            .getOrNull()

    }

    fun clearError() {

        _error.value = null

    }
    fun refreshJobs() {

        observeJobs()

    }

}