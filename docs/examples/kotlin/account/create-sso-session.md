```kotlin
import io.appwrite.Client
import io.appwrite.coroutines.CoroutineCallback
import io.appwrite.services.Account

val client = Client(context)
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID

val account = Account(client)

account.createSSOSession(
    activity = activity,
    providerId = "<PROVIDER_ID>", 
    success = "https://example.com", // (optional)
    failure = "https://example.com", // (optional)
    state = "<STATE>", // (optional)
)
```
