package com.example.crmandroid

class LoginRepository(private val api: ApiService, private val tokens: TokenStore) {
    suspend fun login(email: String, password: String): Result<Unit> = runCatching {
        val res = api.login(LoginRequest(email, password))
        tokens.save(res.accessToken)
    }
}
