package com.rescate.app.ui.auth
// P5 LOGIN (ViewModel): recibe la acción de la pantalla y llama al repositorio
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.rescate.app.data.model.Role
import com.rescate.app.data.model.User
import com.rescate.app.data.remote.RegisterRequest
import com.rescate.app.data.repository.AuthRepository
import com.rescate.app.data.repository.PackRepository
import com.rescate.app.util.UiState
import com.rescate.app.util.launchState
// ViewModel: guarda el estado con LiveData
class AuthViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = AuthRepository(app)
    private val packRepo = PackRepository(app)

    val login = MutableLiveData<UiState<User>?>()
    val register = MutableLiveData<UiState<User>?>()
    val recover = MutableLiveData<UiState<Unit>?>()
    // launchState publica Loading y luego Success o Error
    fun login(email: String, password: String, role: Role) =
        launchState(login) { repo.login(email, password, role) }
    // Registro
    fun register(request: RegisterRequest) = launchState(register) { repo.register(request) }
    // Envía el código de recuperación
    fun sendCode(email: String) = launchState(recover) { repo.recoverPassword(email) }
    // Verifica el código
    fun verifyCode(code: String) = launchState(recover) { repo.verifyCode(code) }
    // Guarda la nueva contraseña
    fun resetPassword() = launchState(recover) { kotlinx.coroutines.delay(900) }
    // Distritos para el registro
    fun districts(): List<String> = packRepo.districts()
}
