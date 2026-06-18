# Règles ProGuard du projet.
# La minification est désactivée (isMinifyEnabled = false), ce fichier est donc
# présent pour la complétude du projet mais n'a pas d'effet en l'état.

# Kotlinx Serialization : conserver les classes @Serializable et leurs serializers
# (utile si vous activez la minification plus tard).
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.**
-keepclassmembers class **$$serializer { *; }
-keepclasseswithmembers,allowshrinking class kotlinx.serialization.json.** { *; }
