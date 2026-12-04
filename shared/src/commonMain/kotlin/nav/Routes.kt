package nav

import kotlinx.serialization.Serializable

@Serializable
data object BerandaRoute

@Serializable
data class DetailTugasRoute(val id: String)

@Serializable
data object FormTugasRoute

@Serializable
data object AsistenRoute

@Serializable
data object ProfilRoute
