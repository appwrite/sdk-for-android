```kotlin
import io.appwrite.Client
import io.appwrite.coroutines.CoroutineCallback
import io.appwrite.services.Apps
import io.appwrite.enums.UsageRange

val client = Client(context)
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID

val apps = Apps(client)

val result = apps.getUsage(
    appId = "<APP_ID>", 
    range = UsageRange.TWENTY_FOUR_HOURS, // (optional)
)
```
