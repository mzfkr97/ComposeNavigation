package com.rzhurid.core.ext

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

fun CoroutineScope.safeLaunch(
    errorHandler: suspend (throwable: Throwable) -> Unit = {},
    launchBody: suspend CoroutineScope.() -> Unit,
): Job {
    return this.launch(
        context = CoroutineExceptionHandler { _, throwable ->
            this.launch { errorHandler.invoke(throwable) }
        },
        block = launchBody::invoke
    )
}
