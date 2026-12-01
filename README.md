# Bytevex Annotations

Lekki moduł adnotacji `compileOnly` (Java 8+, **0 zależności**) dla hybrydowego obfuskatora **Bytevex**.

Adnotacje mają retencję `RetentionPolicy.CLASS` — są widoczne dla silnika Bytevex podczas analizy bajtkodu, a w trakcie działania aplikacji (runtime) **nie wymagają dołączania tej biblioteki do wynikowego JAR-a**.

---

## Instalacja (Gradle / Maven przez JitPack)

### Gradle (Kotlin DSL — `build.gradle.kts`)
```kotlin
repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    compileOnly("com.github.grz3siekk:bytevex-annotations:1.1.0")
}
```

### Gradle (Groovy — `build.gradle`)
```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.grz3siekk:bytevex-annotations:1.1.0'
}
```

### Maven (`pom.xml`)
```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.github.grz3siekk</groupId>
        <artifactId>bytevex-annotations</artifactId>
        <version>1.1.0</version>
        <scope>provided</scope>
    </dependency>
</dependencies>
```

---

## Dostępne adnotacje

| Adnotacja / Enum | Zastosowanie |
| :--- | :--- |
| `@ProtectKeep` | Zachowuje oryginalną nazwę i sygnaturę klasy, metody, pola lub konstruktora (`skipObfuscation = true` wyłącza też transformacje ciała). |
| `@ProtectFlow` | Nadpisuje intensywność obfuskacji przepływu sterowania (`FlowIntensity`: `DEFAULT`, `OFF`, `LIGHT`, `BALANCED`, `HEAVY`). |
| `@ProtectNative` | Oznacza klasę lub metodę do kompilacji natywnej C++20/JNI (`VmTier.NONE`) albo wirtualizacji (`VmTier.NORMAL`, `VmTier.ULTRA`). |

### Przykład użycia
```java
import com.bytevex.annotations.FlowIntensity;
import com.bytevex.annotations.ProtectFlow;
import com.bytevex.annotations.ProtectKeep;
import com.bytevex.annotations.ProtectNative;
import com.bytevex.annotations.VmTier;

public class LicenseService {

    @ProtectKeep
    public static String getPublicApiVersion() {
        return "1.0.0";
    }

    @ProtectFlow(level = FlowIntensity.HEAVY)
    public boolean quickSanityCheck(int code) {
        return (code ^ 0x5A5A) == 0x1337;
    }

    @ProtectNative(vm = VmTier.ULTRA)
    public boolean verifyLicenseKey(String key) {
        return key != null && key.startsWith("BVX-");
    }
}
```

---

## Budowanie lokalne

```bash
./gradlew build publishToMavenLocal
```

## Licencja

[MIT](LICENSE)
