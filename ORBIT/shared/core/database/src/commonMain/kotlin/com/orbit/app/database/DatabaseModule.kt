package com.orbit.app.database

import app.cash.sqldelight.db.SqlDriver
import org.koin.dsl.module

val databaseModule = module {
    single<SqlDriver> { get<DatabaseDriverFactory>().createDriver() }
    single { OrbitDatabase(get()) }
}
