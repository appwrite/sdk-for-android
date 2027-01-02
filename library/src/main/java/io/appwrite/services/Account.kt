package io.appwrite.services

import android.net.Uri
import androidx.activity.ComponentActivity
import io.appwrite.Client
import io.appwrite.Service
import io.appwrite.WebAuthComponent
import io.appwrite.exceptions.AppwriteException
import io.appwrite.extensions.classOf
import io.appwrite.extensions.fromJson
import io.appwrite.models.*
import java.io.File

/**
 * The Account service allows you to authenticate and manage a user account.
 */
class Account(client: Client) : Service(client) {
    /**
     * Get the currently logged in user.
     *
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> get(
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = "/account"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Get the currently logged in user.
     *
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun get(): io.appwrite.models.User<Map<String, Any>> = get(
        nestedType = classOf(),
    )

    /**
     * Use this endpoint to allow a new user to register a new account in your project. After the user registration completes successfully, you can use the [/account/verfication](https://appwrite.io/docs/references/cloud/client-web/account#createVerification) route to start verifying the user email address. To allow the new user to login to their new account, you need to create a new [account session](https://appwrite.io/docs/references/cloud/client-web/account#createEmailSession).
     *
     * @param userId User ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param email User email.
     * @param password New user password. Must be between 8 and 256 chars.
     * @param name User name. Max length: 128 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> create(
        userId: String,
        email: String,
        password: String,
        name: String? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = "/account"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "email" to email,
            "password" to password,
            "name" to name,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Use this endpoint to allow a new user to register a new account in your project. After the user registration completes successfully, you can use the [/account/verfication](https://appwrite.io/docs/references/cloud/client-web/account#createVerification) route to start verifying the user email address. To allow the new user to login to their new account, you need to create a new [account session](https://appwrite.io/docs/references/cloud/client-web/account#createEmailSession).
     *
     * @param userId User ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param email User email.
     * @param password New user password. Must be between 8 and 256 chars.
     * @param name User name. Max length: 128 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun create(
        userId: String,
        email: String,
        password: String,
        name: String? = null,
    ): io.appwrite.models.User<Map<String, Any>> = create(
        userId,
        email,
        password,
        name,
        nestedType = classOf(),
    )

    /**
     * Get a list of the OAuth2 consents the current user has given to third-party apps.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.Oauth2ConsentList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listConsents(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.Oauth2ConsentList {
        val apiPath = "/account/consents"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Oauth2ConsentList = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Oauth2ConsentList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Oauth2ConsentList::class.java,
            converter,
        )
    }

    /**
     * Get an OAuth2 consent the current user has given to a third-party app by its unique ID.
     *
     * @param consentId Consent unique ID.
     * @return [io.appwrite.models.Oauth2Consent]
     */
    @Throws(AppwriteException::class)
    suspend fun getConsent(
        consentId: String,
    ): io.appwrite.models.Oauth2Consent {
        if (consentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"consentId\"")
        }
        val apiPath = ("/account/consents/{consentId}"
            .replace("{consentId}", Client.encodePath(consentId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Oauth2Consent = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Oauth2Consent.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Oauth2Consent::class.java,
            converter,
        )
    }

    /**
     * Delete an OAuth2 consent by its unique ID. All token families issued under the consent are revoked, and the app must ask for consent again to regain access.
     *
     * @param consentId Consent unique ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteConsent(
        consentId: String,
    ): Any {
        if (consentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"consentId\"")
        }
        val apiPath = ("/account/consents/{consentId}"
            .replace("{consentId}", Client.encodePath(consentId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Get a list of the token families issued under an OAuth2 consent. Each entry represents one authorized device or session; the token secrets themselves are never returned.
     *
     * @param consentId Consent unique ID.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.Oauth2ConsentTokenList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listConsentTokens(
        consentId: String,
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.Oauth2ConsentTokenList {
        if (consentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"consentId\"")
        }
        val apiPath = ("/account/consents/{consentId}/tokens"
            .replace("{consentId}", Client.encodePath(consentId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Oauth2ConsentTokenList = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Oauth2ConsentTokenList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Oauth2ConsentTokenList::class.java,
            converter,
        )
    }

    /**
     * Get a token family issued under an OAuth2 consent by its unique ID. The token secrets themselves are never returned.
     *
     * @param consentId Consent unique ID.
     * @param tokenId Token unique ID.
     * @return [io.appwrite.models.Oauth2ConsentToken]
     */
    @Throws(AppwriteException::class)
    suspend fun getConsentToken(
        consentId: String,
        tokenId: String,
    ): io.appwrite.models.Oauth2ConsentToken {
        if (consentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"consentId\"")
        }
        if (tokenId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"tokenId\"")
        }
        val apiPath = ("/account/consents/{consentId}/tokens/{tokenId}"
            .replace("{consentId}", Client.encodePath(consentId))
            .replace("{tokenId}", Client.encodePath(tokenId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Oauth2ConsentToken = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Oauth2ConsentToken.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Oauth2ConsentToken::class.java,
            converter,
        )
    }

    /**
     * Delete a token family issued under an OAuth2 consent by its unique ID. The access and refresh tokens of the family stop working immediately; other token families and the consent itself are unaffected.
     *
     * @param consentId Consent unique ID.
     * @param tokenId Token unique ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteConsentToken(
        consentId: String,
        tokenId: String,
    ): Any {
        if (consentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"consentId\"")
        }
        if (tokenId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"tokenId\"")
        }
        val apiPath = ("/account/consents/{consentId}/tokens/{tokenId}"
            .replace("{consentId}", Client.encodePath(consentId))
            .replace("{tokenId}", Client.encodePath(tokenId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Create an account switching device. A device is a container, scoped to one browser or app install, that holds multiple sessions and tracks which one is active. Once a device exists, session creation endpoints attach the new session to it automatically, so a single browser can stay signed in to several accounts and switch between them. A device holds at most one session per user: signing in again as a user it already holds replaces that user's session. The device lives as long as its newest session.
     *
     * The device secret is returned in a cookie. Run this on app start: if the browser already has a valid device, the existing one is returned with the same status code instead of an error, so it is always safe to call.
     *
     * Every session that joins the device rotates the device secret and re-issues the cookie, so an earlier copy of the secret stops working. A client that keeps the secret itself, rather than relying on the cookie, must replace it from each session response.
     *
     * @return [io.appwrite.models.Device]
     */
    @Throws(AppwriteException::class)
    suspend fun createDevice(): io.appwrite.models.Device {
        val apiPath = "/account/devices"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Device = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Device.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Device::class.java,
            converter,
        )
    }

    /**
     * Get the account switching device for the current browser, including every session it holds, the name of the user each session belongs to, and the ID of the active session. Use the string 'current' to reference the current browser's device.
     *
     * @param deviceId Device ID. Use the string 'current' to reference the device of the current browser.
     * @return [io.appwrite.models.Device]
     */
    @Throws(AppwriteException::class)
    suspend fun getDevice(
        deviceId: String,
    ): io.appwrite.models.Device {
        if (deviceId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"deviceId\"")
        }
        val apiPath = ("/account/devices/{deviceId}"
            .replace("{deviceId}", Client.encodePath(deviceId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Device = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Device.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Device::class.java,
            converter,
        )
    }

    /**
     * Delete the account switching device for the current browser. Every session the device holds is signed out, each firing its own session delete event, the device is removed, and both the device and session cookies are cleared. Use the string 'current' to reference the current browser's device.
     *
     * @param deviceId Device ID. Use the string 'current' to reference the device of the current browser.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteDevice(
        deviceId: String,
    ): Any {
        if (deviceId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"deviceId\"")
        }
        val apiPath = ("/account/devices/{deviceId}"
            .replace("{deviceId}", Client.encodePath(deviceId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Switch the active account on an account switching device to one of the sessions it holds. The chosen session becomes active and its secret is written to the browser's session cookie, so subsequent requests authenticate as that account. Use the string 'current' to reference the current browser's device.
     *
     * Switching rotates the chosen session's secret. Any other holder of that session, such as a copy kept elsewhere, stops working, so a session should not be shared across devices.
     *
     * @param deviceId Device ID. Use the string 'current' to reference the device of the current browser.
     * @param sessionId ID of the session, held by the device, to make active.
     * @return [io.appwrite.models.Session]
     */
    @Throws(AppwriteException::class)
    suspend fun updateDeviceSession(
        deviceId: String,
        sessionId: String,
    ): io.appwrite.models.Session {
        if (deviceId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"deviceId\"")
        }
        val apiPath = ("/account/devices/{deviceId}/session"
            .replace("{deviceId}", Client.encodePath(deviceId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "sessionId" to sessionId,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Update currently logged in user account email address. After changing user address, the user confirmation status will get reset. A new confirmation email is not sent automatically however you can use the send confirmation email endpoint again to send the confirmation email. For security measures, user password is required to complete this request.
     * This endpoint can also be used to convert an anonymous account to a normal one, by passing an email address and a new password.
     *
     *
     * @param email User email.
     * @param password User password. Must be at least 8 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateEmail(
        email: String,
        password: String,
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = "/account/email"
        val apiParams = mutableMapOf<String, Any?>(
            "email" to email,
            "password" to password,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update currently logged in user account email address. After changing user address, the user confirmation status will get reset. A new confirmation email is not sent automatically however you can use the send confirmation email endpoint again to send the confirmation email. For security measures, user password is required to complete this request.
     * This endpoint can also be used to convert an anonymous account to a normal one, by passing an email address and a new password.
     *
     *
     * @param email User email.
     * @param password User password. Must be at least 8 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateEmail(
        email: String,
        password: String,
    ): io.appwrite.models.User<Map<String, Any>> = updateEmail(
        email,
        password,
        nestedType = classOf(),
    )

    /**
     * Get the list of identities for the currently logged in user.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: userId, provider, providerUid, providerEmail, providerAccessTokenExpiry
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.IdentityList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listIdentities(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.IdentityList {
        val apiPath = "/account/identities"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.IdentityList = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.IdentityList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.IdentityList::class.java,
            converter,
        )
    }

    /**
     * Delete an identity by its unique ID.
     *
     * @param identityId Identity ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteIdentity(
        identityId: String,
    ): Any {
        if (identityId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"identityId\"")
        }
        val apiPath = ("/account/identities/{identityId}"
            .replace("{identityId}", Client.encodePath(identityId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Use this endpoint to create a JSON Web Token. You can use the resulting JWT to authenticate on behalf of the current user when working with the Appwrite server-side API and SDKs. The JWT secret is valid for 15 minutes from its creation and will be invalid if the user will logout in that time frame.
     *
     * @param duration Time in seconds before JWT expires. Default duration is 900 seconds, and maximum is 3600 seconds.
     * @return [io.appwrite.models.Jwt]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createJWT(
        duration: Long? = null,
    ): io.appwrite.models.Jwt {
        val apiPath = "/account/jwts"
        val apiParams = mutableMapOf<String, Any?>(
            "duration" to duration,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Jwt = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Jwt.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Jwt::class.java,
            converter,
        )
    }

    /**
     * Get the team memberships of the currently logged in user.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: userId, teamId, invited, joined, confirm, roles
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.MembershipList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listMemberships(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.MembershipList {
        val apiPath = "/account/memberships"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MembershipList = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MembershipList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MembershipList::class.java,
            converter,
        )
    }

    /**
     * Enable or disable MFA on an account.
     *
     * @param mfa Enable or disable MFA.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateMFA(
        mfa: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = "/account/mfa"
        val apiParams = mutableMapOf<String, Any?>(
            "mfa" to mfa,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Enable or disable MFA on an account.
     *
     * @param mfa Enable or disable MFA.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateMFA(
        mfa: Boolean,
    ): io.appwrite.models.User<Map<String, Any>> = updateMFA(
        mfa,
        nestedType = classOf(),
    )

    /**
     * Add an authenticator app to be used as an MFA factor. Verify the authenticator using the [verify authenticator](/docs/references/cloud/client-web/account#updateMfaAuthenticator) method.
     *
     * @param type Type of authenticator. Must be `totp`
     * @return [io.appwrite.models.MfaType]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.createMFAAuthenticator` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.createMFAAuthenticator")
    )
    @Throws(AppwriteException::class)
    suspend fun createMfaAuthenticator(
        type: io.appwrite.enums.AuthenticatorType,
    ): io.appwrite.models.MfaType {
        val apiPath = ("/account/mfa/authenticators/{type}"
            .replace("{type}", Client.encodePath(type.value))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaType = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaType.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaType::class.java,
            converter,
        )
    }

    /**
     * Add an authenticator app to be used as an MFA factor. Verify the authenticator using the [verify authenticator](/docs/references/cloud/client-web/account#updateMfaAuthenticator) method.
     *
     * @param type Type of authenticator. Must be `totp`
     * @return [io.appwrite.models.MfaType]
     */
    @Throws(AppwriteException::class)
    suspend fun createMFAAuthenticator(
        type: io.appwrite.enums.AuthenticatorType,
    ): io.appwrite.models.MfaType {
        val apiPath = ("/account/mfa/authenticators/{type}"
            .replace("{type}", Client.encodePath(type.value))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaType = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaType.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaType::class.java,
            converter,
        )
    }

    /**
     * Verify an authenticator app after adding it using the [add authenticator](/docs/references/cloud/client-web/account#createMfaAuthenticator) method.
     *
     * @param type Type of authenticator.
     * @param otp Valid verification token.
     * @return [io.appwrite.models.User<T>]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.updateMFAAuthenticator` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.updateMFAAuthenticator")
    )
    @Throws(AppwriteException::class)
    suspend fun <T> updateMfaAuthenticator(
        type: io.appwrite.enums.AuthenticatorType,
        otp: String,
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = ("/account/mfa/authenticators/{type}"
            .replace("{type}", Client.encodePath(type.value))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "otp" to otp,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Verify an authenticator app after adding it using the [add authenticator](/docs/references/cloud/client-web/account#createMfaAuthenticator) method.
     *
     * @param type Type of authenticator.
     * @param otp Valid verification token.
     * @return [io.appwrite.models.User<T>]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.updateMFAAuthenticator` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.updateMFAAuthenticator")
    )
    @Throws(AppwriteException::class)
    suspend fun updateMfaAuthenticator(
        type: io.appwrite.enums.AuthenticatorType,
        otp: String,
    ): io.appwrite.models.User<Map<String, Any>> = updateMfaAuthenticator(
        type,
        otp,
        nestedType = classOf(),
    )

    /**
     * Verify an authenticator app after adding it using the [add authenticator](/docs/references/cloud/client-web/account#createMfaAuthenticator) method.
     *
     * @param type Type of authenticator.
     * @param otp Valid verification token.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateMFAAuthenticator(
        type: io.appwrite.enums.AuthenticatorType,
        otp: String,
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = ("/account/mfa/authenticators/{type}"
            .replace("{type}", Client.encodePath(type.value))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "otp" to otp,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Verify an authenticator app after adding it using the [add authenticator](/docs/references/cloud/client-web/account#createMfaAuthenticator) method.
     *
     * @param type Type of authenticator.
     * @param otp Valid verification token.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateMFAAuthenticator(
        type: io.appwrite.enums.AuthenticatorType,
        otp: String,
    ): io.appwrite.models.User<Map<String, Any>> = updateMFAAuthenticator(
        type,
        otp,
        nestedType = classOf(),
    )

    /**
     * Delete an authenticator for a user by ID.
     *
     * @param type Type of authenticator.
     * @return [Any]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.deleteMFAAuthenticator` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.deleteMFAAuthenticator")
    )
    @Throws(AppwriteException::class)
    suspend fun deleteMfaAuthenticator(
        type: io.appwrite.enums.AuthenticatorType,
    ): Any {
        val apiPath = ("/account/mfa/authenticators/{type}"
            .replace("{type}", Client.encodePath(type.value))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Delete an authenticator for a user by ID.
     *
     * @param type Type of authenticator.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteMFAAuthenticator(
        type: io.appwrite.enums.AuthenticatorType,
    ): Any {
        val apiPath = ("/account/mfa/authenticators/{type}"
            .replace("{type}", Client.encodePath(type.value))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Begin the process of MFA verification after sign-in. Finish the flow with [updateMfaChallenge](/docs/references/cloud/client-web/account#updateMfaChallenge) method.
     *
     * @param factor Factor used for verification. Must be one of following: `email`, `phone`, `totp`, `recoveryCode`, `custom`.
     * @return [io.appwrite.models.MfaChallenge]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.createMFAChallenge` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.createMFAChallenge")
    )
    @Throws(AppwriteException::class)
    suspend fun createMfaChallenge(
        factor: io.appwrite.enums.AuthenticationFactor,
    ): io.appwrite.models.MfaChallenge {
        val apiPath = "/account/mfa/challenges"
        val apiParams = mutableMapOf<String, Any?>(
            "factor" to factor,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaChallenge = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaChallenge.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaChallenge::class.java,
            converter,
        )
    }

    /**
     * Begin the process of MFA verification after sign-in. Finish the flow with [updateMfaChallenge](/docs/references/cloud/client-web/account#updateMfaChallenge) method.
     *
     * @param factor Factor used for verification. Must be one of following: `email`, `phone`, `totp`, `recoveryCode`, `custom`.
     * @return [io.appwrite.models.MfaChallenge]
     */
    @Throws(AppwriteException::class)
    suspend fun createMFAChallenge(
        factor: io.appwrite.enums.AuthenticationFactor,
    ): io.appwrite.models.MfaChallenge {
        val apiPath = "/account/mfa/challenges"
        val apiParams = mutableMapOf<String, Any?>(
            "factor" to factor,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaChallenge = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaChallenge.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaChallenge::class.java,
            converter,
        )
    }

    /**
     * Complete the MFA challenge by providing the one-time password. Finish the process of MFA verification by providing the one-time password. To begin the flow, use [createMfaChallenge](/docs/references/cloud/client-web/account#createMfaChallenge) method.
     *
     * @param challengeId ID of the challenge.
     * @param otp Valid verification token.
     * @return [io.appwrite.models.Session]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.updateMFAChallenge` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.updateMFAChallenge")
    )
    @Throws(AppwriteException::class)
    suspend fun updateMfaChallenge(
        challengeId: String,
        otp: String,
    ): io.appwrite.models.Session {
        val apiPath = "/account/mfa/challenges"
        val apiParams = mutableMapOf<String, Any?>(
            "challengeId" to challengeId,
            "otp" to otp,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Complete the MFA challenge by providing the one-time password. Finish the process of MFA verification by providing the one-time password. To begin the flow, use [createMfaChallenge](/docs/references/cloud/client-web/account#createMfaChallenge) method.
     *
     * @param challengeId ID of the challenge.
     * @param otp Valid verification token.
     * @return [io.appwrite.models.Session]
     */
    @Throws(AppwriteException::class)
    suspend fun updateMFAChallenge(
        challengeId: String,
        otp: String,
    ): io.appwrite.models.Session {
        val apiPath = "/account/mfa/challenges"
        val apiParams = mutableMapOf<String, Any?>(
            "challengeId" to challengeId,
            "otp" to otp,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * List the factors available on the account to be used as a MFA challange.
     *
     * @return [io.appwrite.models.MfaFactors]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.listMFAFactors` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.listMFAFactors")
    )
    @Throws(AppwriteException::class)
    suspend fun listMfaFactors(): io.appwrite.models.MfaFactors {
        val apiPath = "/account/mfa/factors"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaFactors = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaFactors.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaFactors::class.java,
            converter,
        )
    }

    /**
     * List the factors available on the account to be used as a MFA challange.
     *
     * @return [io.appwrite.models.MfaFactors]
     */
    @Throws(AppwriteException::class)
    suspend fun listMFAFactors(): io.appwrite.models.MfaFactors {
        val apiPath = "/account/mfa/factors"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaFactors = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaFactors.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaFactors::class.java,
            converter,
        )
    }

    /**
     * Get recovery codes that can be used as backup for MFA flow. Before getting codes, they must be generated using [createMfaRecoveryCodes](/docs/references/cloud/client-web/account#createMfaRecoveryCodes) method. An OTP challenge is required to read recovery codes.
     *
     * @return [io.appwrite.models.MfaRecoveryCodes]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.getMFARecoveryCodes` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.getMFARecoveryCodes")
    )
    @Throws(AppwriteException::class)
    suspend fun getMfaRecoveryCodes(): io.appwrite.models.MfaRecoveryCodes {
        val apiPath = "/account/mfa/recovery-codes"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaRecoveryCodes = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaRecoveryCodes.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaRecoveryCodes::class.java,
            converter,
        )
    }

    /**
     * Get recovery codes that can be used as backup for MFA flow. Before getting codes, they must be generated using [createMfaRecoveryCodes](/docs/references/cloud/client-web/account#createMfaRecoveryCodes) method. An OTP challenge is required to read recovery codes.
     *
     * @return [io.appwrite.models.MfaRecoveryCodes]
     */
    @Throws(AppwriteException::class)
    suspend fun getMFARecoveryCodes(): io.appwrite.models.MfaRecoveryCodes {
        val apiPath = "/account/mfa/recovery-codes"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaRecoveryCodes = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaRecoveryCodes.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaRecoveryCodes::class.java,
            converter,
        )
    }

    /**
     * Generate recovery codes as backup for MFA flow. It's recommended to generate and show then immediately after user successfully adds their authehticator. Recovery codes can be used as a MFA verification type in [createMfaChallenge](/docs/references/cloud/client-web/account#createMfaChallenge) method.
     *
     * @return [io.appwrite.models.MfaRecoveryCodes]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.createMFARecoveryCodes` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.createMFARecoveryCodes")
    )
    @Throws(AppwriteException::class)
    suspend fun createMfaRecoveryCodes(): io.appwrite.models.MfaRecoveryCodes {
        val apiPath = "/account/mfa/recovery-codes"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaRecoveryCodes = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaRecoveryCodes.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaRecoveryCodes::class.java,
            converter,
        )
    }

    /**
     * Generate recovery codes as backup for MFA flow. It's recommended to generate and show then immediately after user successfully adds their authehticator. Recovery codes can be used as a MFA verification type in [createMfaChallenge](/docs/references/cloud/client-web/account#createMfaChallenge) method.
     *
     * @return [io.appwrite.models.MfaRecoveryCodes]
     */
    @Throws(AppwriteException::class)
    suspend fun createMFARecoveryCodes(): io.appwrite.models.MfaRecoveryCodes {
        val apiPath = "/account/mfa/recovery-codes"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaRecoveryCodes = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaRecoveryCodes.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaRecoveryCodes::class.java,
            converter,
        )
    }

    /**
     * Regenerate recovery codes that can be used as backup for MFA flow. Before regenerating codes, they must be first generated using [createMfaRecoveryCodes](/docs/references/cloud/client-web/account#createMfaRecoveryCodes) method. An OTP challenge is required to regenreate recovery codes.
     *
     * @return [io.appwrite.models.MfaRecoveryCodes]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.updateMFARecoveryCodes` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.updateMFARecoveryCodes")
    )
    @Throws(AppwriteException::class)
    suspend fun updateMfaRecoveryCodes(): io.appwrite.models.MfaRecoveryCodes {
        val apiPath = "/account/mfa/recovery-codes"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaRecoveryCodes = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaRecoveryCodes.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaRecoveryCodes::class.java,
            converter,
        )
    }

    /**
     * Regenerate recovery codes that can be used as backup for MFA flow. Before regenerating codes, they must be first generated using [createMfaRecoveryCodes](/docs/references/cloud/client-web/account#createMfaRecoveryCodes) method. An OTP challenge is required to regenreate recovery codes.
     *
     * @return [io.appwrite.models.MfaRecoveryCodes]
     */
    @Throws(AppwriteException::class)
    suspend fun updateMFARecoveryCodes(): io.appwrite.models.MfaRecoveryCodes {
        val apiPath = "/account/mfa/recovery-codes"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MfaRecoveryCodes = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.MfaRecoveryCodes.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MfaRecoveryCodes::class.java,
            converter,
        )
    }

    /**
     * Update currently logged in user account name.
     *
     * @param name User name. Max length: 128 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateName(
        name: String,
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = "/account/name"
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update currently logged in user account name.
     *
     * @param name User name. Max length: 128 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateName(
        name: String,
    ): io.appwrite.models.User<Map<String, Any>> = updateName(
        name,
        nestedType = classOf(),
    )

    /**
     * Get the list of verified passkeys registered by the currently logged in user.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter and order on the following attributes: $id, $createdAt, $updatedAt, name, accessedAt
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.PasskeyList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listPasskeys(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.PasskeyList {
        val apiPath = "/account/passkeys"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PasskeyList = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.PasskeyList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PasskeyList::class.java,
            converter,
        )
    }

    /**
     * Start registering a passkey for the currently logged in user. The session must have signed in or completed an MFA challenge within the last 10 minutes. Pass the returned `publicKey` options to `navigator.credentials.create()`, then complete the registration with [Update passkey verification](/docs/references/cloud/client-web/account#updatePasskeyVerification). The passkey stays pending until verified, and the challenge expires after 5 minutes.
     *
     * @param passkeyId Passkey ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Passkey name, shown when listing passkeys. Max length: 128 chars.
     * @return [io.appwrite.models.PasskeyChallenge]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createPasskey(
        passkeyId: String? = null,
        name: String? = null,
    ): io.appwrite.models.PasskeyChallenge {
        val apiPath = "/account/passkeys"
        val apiParams = mutableMapOf<String, Any?>(
            "passkeyId" to passkeyId,
            "name" to name,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PasskeyChallenge = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.PasskeyChallenge.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PasskeyChallenge::class.java,
            converter,
        )
    }

    /**
     * Get a verified passkey of the currently logged in user by its unique ID.
     *
     * @param passkeyId Passkey ID.
     * @return [io.appwrite.models.Passkey]
     */
    @Throws(AppwriteException::class)
    suspend fun getPasskey(
        passkeyId: String,
    ): io.appwrite.models.Passkey {
        if (passkeyId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"passkeyId\"")
        }
        val apiPath = ("/account/passkeys/{passkeyId}"
            .replace("{passkeyId}", Client.encodePath(passkeyId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Passkey = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Passkey.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Passkey::class.java,
            converter,
        )
    }

    /**
     * Rename a passkey of the currently logged in user.
     *
     * @param passkeyId Passkey ID.
     * @param name Passkey name. Max length: 128 chars.
     * @return [io.appwrite.models.Passkey]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePasskey(
        passkeyId: String,
        name: String,
    ): io.appwrite.models.Passkey {
        if (passkeyId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"passkeyId\"")
        }
        val apiPath = ("/account/passkeys/{passkeyId}"
            .replace("{passkeyId}", Client.encodePath(passkeyId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Passkey = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Passkey.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Passkey::class.java,
            converter,
        )
    }

    /**
     * Delete a passkey from the currently logged in user. The passkey can no longer be used to sign in, although it may remain stored on the user's device. The session must have signed in or completed an MFA challenge within the last 10 minutes.
     *
     * @param passkeyId Passkey ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deletePasskey(
        passkeyId: String,
    ): Any {
        if (passkeyId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"passkeyId\"")
        }
        val apiPath = ("/account/passkeys/{passkeyId}"
            .replace("{passkeyId}", Client.encodePath(passkeyId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Complete a passkey registration started with [Create passkey](/docs/references/cloud/client-web/account#createPasskey). Pass the JSON form of the credential returned by `navigator.credentials.create()`, for example `credential.toJSON()`. Each registration can be verified once; a failed attempt requires starting it again.
     *
     * @param passkeyId Passkey ID.
     * @param credential Registration credential returned by the authenticator, in the JSON form produced by `PublicKeyCredential.toJSON()`.
     * @return [io.appwrite.models.Passkey]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePasskeyVerification(
        passkeyId: String,
        credential: Map<String, Any?>,
    ): io.appwrite.models.Passkey {
        if (passkeyId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"passkeyId\"")
        }
        val apiPath = ("/account/passkeys/{passkeyId}/verification"
            .replace("{passkeyId}", Client.encodePath(passkeyId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "credential" to credential,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Passkey = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Passkey.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Passkey::class.java,
            converter,
        )
    }

    /**
     * Update currently logged in user password. For validation, user is required to pass in the new password, and the old password. For users created with OAuth, Team Invites and Magic URL, oldPassword is optional.
     *
     * @param password New user password. Must be at least 8 chars.
     * @param oldPassword Current user password. Max length: 256 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updatePassword(
        password: String,
        oldPassword: String? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = "/account/password"
        val apiParams = mutableMapOf<String, Any?>(
            "password" to password,
            "oldPassword" to oldPassword,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update currently logged in user password. For validation, user is required to pass in the new password, and the old password. For users created with OAuth, Team Invites and Magic URL, oldPassword is optional.
     *
     * @param password New user password. Must be at least 8 chars.
     * @param oldPassword Current user password. Max length: 256 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updatePassword(
        password: String,
        oldPassword: String? = null,
    ): io.appwrite.models.User<Map<String, Any>> = updatePassword(
        password,
        oldPassword,
        nestedType = classOf(),
    )

    /**
     * Update the currently logged in user's phone number. After updating the phone number, the phone verification status will be reset. A confirmation SMS is not sent automatically, however you can use the [POST /account/verification/phone](https://appwrite.io/docs/references/cloud/client-web/account#createPhoneVerification) endpoint to send a confirmation SMS.
     *
     * @param phone Phone number. Format this number with a leading '+' and a country code, e.g., +16175551212.
     * @param password User password. Must be at least 8 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updatePhone(
        phone: String,
        password: String,
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = "/account/phone"
        val apiParams = mutableMapOf<String, Any?>(
            "phone" to phone,
            "password" to password,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update the currently logged in user's phone number. After updating the phone number, the phone verification status will be reset. A confirmation SMS is not sent automatically, however you can use the [POST /account/verification/phone](https://appwrite.io/docs/references/cloud/client-web/account#createPhoneVerification) endpoint to send a confirmation SMS.
     *
     * @param phone Phone number. Format this number with a leading '+' and a country code, e.g., +16175551212.
     * @param password User password. Must be at least 8 chars.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePhone(
        phone: String,
        password: String,
    ): io.appwrite.models.User<Map<String, Any>> = updatePhone(
        phone,
        password,
        nestedType = classOf(),
    )

    /**
     * Get the preferences as a key-value object for the currently logged in user.
     *
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> getPrefs(
        nestedType: Class<T>,
    ): io.appwrite.models.Preferences<T> {
        val apiPath = "/account/prefs"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Preferences<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Preferences.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Get the preferences as a key-value object for the currently logged in user.
     *
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun getPrefs(): io.appwrite.models.Preferences<Map<String, Any>> = getPrefs(
        nestedType = classOf(),
    )

    /**
     * Update currently logged in user account preferences. The object you pass is stored as is, and replaces any previous value. The maximum allowed prefs size is 64kB and throws error if exceeded.
     *
     * @param prefs Prefs key-value JSON object.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updatePrefs(
        prefs: Map<String, Any?>,
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = "/account/prefs"
        val apiParams = mutableMapOf<String, Any?>(
            "prefs" to prefs,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update currently logged in user account preferences. The object you pass is stored as is, and replaces any previous value. The maximum allowed prefs size is 64kB and throws error if exceeded.
     *
     * @param prefs Prefs key-value JSON object.
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePrefs(
        prefs: Map<String, Any?>,
    ): io.appwrite.models.User<Map<String, Any>> = updatePrefs(
        prefs,
        nestedType = classOf(),
    )

    /**
     * Sends the user an email with a temporary secret key for password reset. When the user clicks the confirmation link he is redirected back to your app password reset URL with the secret key and email address values attached to the URL query string. Use the query string params to submit a request to the [PUT /account/recovery](https://appwrite.io/docs/references/cloud/client-web/account#updateRecovery) endpoint to complete the process. The verification link sent to the user's email address is valid for 1 hour.
     *
     * @param email User email.
     * @param url URL to redirect the user back to your app from the recovery email. Only URLs from hostnames in your project platform list are allowed. This requirement helps to prevent an [open redirect](https://cheatsheetseries.owasp.org/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.html) attack against your project API.
     * @return [io.appwrite.models.Token]
     */
    @Throws(AppwriteException::class)
    suspend fun createRecovery(
        email: String,
        url: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/recovery"
        val apiParams = mutableMapOf<String, Any?>(
            "email" to email,
            "url" to url,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to complete the user account password reset. Both the **userId** and **secret** arguments will be passed as query parameters to the redirect URL you have provided when sending your request to the [POST /account/recovery](https://appwrite.io/docs/references/cloud/client-web/account#createRecovery) endpoint.
     *
     * Please note that in order to avoid a [Redirect Attack](https://github.com/OWASP/CheatSheetSeries/blob/master/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.md) the only valid redirect URLs are the ones from domains you have set when adding your platforms in the console interface.
     *
     * The new password must satisfy the project's enabled password policies, including custom deny lists. Dictionary entries match the entire password case-sensitively; personal-data terms match substrings case-insensitively. Personal-data validation runs after token verification against the recovered user's ID, name, email, and phone, closing the previous recovery gap for profile-based checks. A rejected password leaves the existing credentials unchanged and the recovery token usable.
     *
     *
     * @param userId User ID.
     * @param secret Valid reset token.
     * @param password New user password. Must be between 8 and 256 chars.
     * @return [io.appwrite.models.Token]
     */
    @Throws(AppwriteException::class)
    suspend fun updateRecovery(
        userId: String,
        secret: String,
        password: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/recovery"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "secret" to secret,
            "password" to password,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to send a 6-digit password recovery code to the user's email address. Unlike [createRecovery](https://appwrite.io/docs/references/cloud/client-web/account#createRecovery), this method requires no redirect URL, which makes it suitable for mobile and desktop apps that cannot host a recovery page. Learn more about how to [complete the recovery process](https://appwrite.io/docs/references/cloud/client-web/account#updateRecoveryOTP). The code sent to the user's email address is valid for 15 minutes.
     *
     * Enable the **phrase** parameter to include a randomly generated security phrase in both the email and the response. Showing that phrase in your app lets the user confirm the email genuinely came from your request, which helps protect against phishing.
     *
     *
     * @param email User email.
     * @param phrase Toggle for security phrase. If enabled, email will be sent with a randomly generated phrase and the phrase will also be included in the response. Confirming phrases match increases the security of your authentication flow.
     * @return [io.appwrite.models.Token]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createRecoveryOTP(
        email: String,
        phrase: Boolean? = null,
    ): io.appwrite.models.Token {
        val apiPath = "/account/recovery/otp"
        val apiParams = mutableMapOf<String, Any?>(
            "email" to email,
            "phrase" to phrase,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to complete the user password recovery process using the 6-digit code that was emailed by [createRecoveryOTP](https://appwrite.io/docs/references/cloud/client-web/account#createRecoveryOTP). Pass the token's `$id` that createRecoveryOTP returned as **tokenId**, along with the **secret** code from the email and the new **password** to set. If confirmed, this route will return a 200 status code, the code is consumed and the user's password is updated.
     *
     * The new password must satisfy the project's enabled password policies, including custom deny lists. Dictionary entries match the entire password case-sensitively; personal-data terms match substrings case-insensitively. Personal-data validation runs after token verification against the recovered user's ID, name, email, and phone, closing the previous recovery gap for profile-based checks. A rejected password leaves the existing credentials unchanged and the recovery token usable.
     *
     *
     * @param tokenId Token ID: the `$id` of the token createRecoveryOTP returned.
     * @param secret Valid recovery OTP code.
     * @param password New user password. Must be between 8 and 256 chars.
     * @return [io.appwrite.models.Token]
     */
    @Throws(AppwriteException::class)
    suspend fun updateRecoveryOTP(
        tokenId: String,
        secret: String,
        password: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/recovery/otp"
        val apiParams = mutableMapOf<String, Any?>(
            "tokenId" to tokenId,
            "secret" to secret,
            "password" to password,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Get the list of active sessions across different devices for the currently logged in user.
     *
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.SessionList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listSessions(
        total: Boolean? = null,
    ): io.appwrite.models.SessionList {
        val apiPath = "/account/sessions"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SessionList = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.SessionList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SessionList::class.java,
            converter,
        )
    }

    /**
     * Delete all sessions from the user account and remove any sessions cookies from the end client. Pass `current` as false to keep the session making the request and sign out of every other session.
     *
     * @param current Delete the current session too. Use false to sign out of every other session while staying signed in on this one.
     * @return [Any]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun deleteSessions(
        current: Boolean? = null,
    ): Any {
        val apiPath = "/account/sessions"
        val apiParams = mutableMapOf<String, Any?>(
            "current" to current,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Use this endpoint to allow a new user to register an anonymous account in your project. This route will also create a new session for the user. To allow the new user to convert an anonymous account to a normal account, you need to update its [email and password](https://appwrite.io/docs/references/cloud/client-web/account#updateEmail) or create an [OAuth2 session](https://appwrite.io/docs/references/cloud/client-web/account#CreateOAuth2Session).
     *
     * @return [io.appwrite.models.Session]
     */
    @Throws(AppwriteException::class)
    suspend fun createAnonymousSession(): io.appwrite.models.Session {
        val apiPath = "/account/sessions/anonymous"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Allow the user to login into their account by providing a valid email and password combination. This route will create a new session for the user. Use the optional `duration` parameter to create a shorter session, for example when the user doesn't choose "remember me". It must be at least 60 seconds and cannot exceed the project maximum session length.
     *
     * A user is limited to 10 active sessions at a time by default. [Learn more about session limits](https://appwrite.io/docs/authentication-security#limits).
     *
     * @param email User email.
     * @param password User password. Must be at least 8 chars.
     * @param duration Session length in seconds. Minimum is 60 seconds, and it cannot exceed the project maximum session length. Defaults to the project maximum session length.
     * @return [io.appwrite.models.Session]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createEmailPasswordSession(
        email: String,
        password: String,
        duration: Long? = null,
    ): io.appwrite.models.Session {
        val apiPath = "/account/sessions/email"
        val apiParams = mutableMapOf<String, Any?>(
            "email" to email,
            "password" to password,
            "duration" to duration,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Allow the user to login to their account using an OpenID Connect ID token obtained natively from the OAuth2 provider, for example via Google Credential Manager on Android or Sign in with Apple on iOS. No browser or redirect is involved: the ID token is verified against the provider's published signing keys and a session is created in a single request.
     *
     * Native sign-in is switched on per provider with its nativeEnabled setting. It is independent of the browser-based flow's enabled setting, which has no effect on this endpoint. The token's audience must match the provider's configured client ID or one of its native client IDs; tokens issued for any other client ID are rejected. For Sign in with Apple, register your app's bundle ID as a native client ID. For Google, the web client ID used by Credential Manager is usually the configured client ID; add your Android and iOS client IDs as native client IDs if your app requests tokens for them.
     *
     * Pass the raw nonce used when requesting the ID token so it can be validated against the token's nonce claim. When signing in with Apple, the nonce is required: hash it with SHA-256 before passing it to the Apple SDK, and send the raw value here - Apple tokens requested without a nonce are rejected. For Google the nonce is optional: it is validated whenever the token carries one, and ignored when the provider issued the token without one. Apple only returns the user's name on the first authorization, and never inside the ID token - capture it on the client and pass it via the name parameter.
     *
     * If there is already an active session, the new session will be attached to the logged-in account. If there are no active sessions, the server will attempt to look for a user with the same email address as the verified email received from the provider and attach the new session to the existing user. If no matching user is found - the server will create a new user.
     *
     * This flow does not return provider refresh tokens. You may pass an access token the provider handed your client, along with its lifetime, to store it on the session - but Appwrite cannot renew it once it expires. If your app needs long-lived access to provider APIs, use the browser-based OAuth2 flow instead.
     *
     * A user is limited to 10 active sessions at a time by default. [Learn more about session limits](https://appwrite.io/docs/authentication-security#limits).
     *
     *
     * @param provider OAuth2 provider that issued the ID token. Currently, supported providers are: apple, google.
     * @param idToken OpenID Connect ID token (JWT) obtained natively from the provider, for example via Google Credential Manager or Sign in with Apple.
     * @param nonce Raw nonce used when requesting the ID token. Required for Apple, and whenever the token carries a nonce claim, which must match it. Ignored when the provider issued the token without a nonce.
     * @param accessToken Provider access token to store alongside the session for calling provider APIs. Never used for authentication.
     * @param accessTokenExpiry Seconds until the provider access token expires, as reported by the provider. Stored so clients can tell when the stored token goes stale.
     * @param name User name. Only used when creating a new user and the ID token has no name claim, such as on the first Sign in with Apple authorization.
     * @return [io.appwrite.models.Session]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createIdTokenSession(
        provider: io.appwrite.enums.IdTokenProvider,
        idToken: String,
        nonce: String? = null,
        accessToken: String? = null,
        accessTokenExpiry: Long? = null,
        name: String? = null,
    ): io.appwrite.models.Session {
        val apiPath = "/account/sessions/id-token"
        val apiParams = mutableMapOf<String, Any?>(
            "provider" to provider,
            "idToken" to idToken,
            "nonce" to nonce,
            "accessToken" to accessToken,
            "accessTokenExpiry" to accessTokenExpiry,
            "name" to name,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Allow the user to login into their account by providing the username and password they use in the project's LDAP directory. The directory verifies the password; on the first sign-in an account is created from the directory entry, and on later sign-ins the name, email and phone follow the directory. This endpoint requires LDAP to be configured and enabled for the project. A user is limited to 10 active sessions at a time by default. [Learn more about session limits](https://appwrite.io/docs/authentication-security#limits).
     *
     * @param username Directory username, matched against the username attribute of the project's LDAP configuration.
     * @param password Directory password.
     * @param duration Session length in seconds. Minimum is 60 seconds, and it cannot exceed the project maximum session length. Defaults to the project maximum session length.
     * @return [io.appwrite.models.Session]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createLDAPSession(
        username: String,
        password: String,
        duration: Long? = null,
    ): io.appwrite.models.Session {
        val apiPath = "/account/sessions/ldap"
        val apiParams = mutableMapOf<String, Any?>(
            "username" to username,
            "password" to password,
            "duration" to duration,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to create a session from token. Provide the **userId** and **secret** parameters from the successful response of authentication flows initiated by token creation. For example, magic URL and phone login. The **userId** can be the account's ID, or the `$id` of the token a token creation method returned. A secret only works with its own token, or with the account's ID.
     *
     * @param userId User ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param secret Valid verification token.
     * @return [io.appwrite.models.Session]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.6.0. Please use `Account.createSession` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.createSession")
    )
    @Throws(AppwriteException::class)
    suspend fun updateMagicURLSession(
        userId: String,
        secret: String,
    ): io.appwrite.models.Session {
        val apiPath = "/account/sessions/magic-url"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "secret" to secret,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Allow the user to login to their account using the OAuth2 provider of their choice. Each OAuth2 provider should be enabled from the Appwrite console first. Use the success and failure arguments to provide a redirect URL's back to your app when login is completed.
     *
     * If there is already an active session, the new session will be attached to the logged-in account. If there are no active sessions, the server will attempt to look for a user with the same email address as the email received from the OAuth2 provider and attach the new session to the existing user. If no matching user is found - the server will create a new user.
     *
     * A user is limited to 10 active sessions at a time by default. [Learn more about session limits](https://appwrite.io/docs/authentication-security#limits).
     *
     *
     * @param provider OAuth2 Provider. Currently, supported providers are: amazon, apple, appwrite, atlassian, auth0, authentik, autodesk, bird, bitbucket, bitly, box, clerk, cloudflare, dailymotion, discord, disqus, dropbox, etsy, facebook, figma, fusionauth, github, gitlab, google, huggingface, instagram, kakao, keycloak, kick, line, linear, linkedin, microsoft, naver, netlify, notion, oidc, okta, patreon, paypal, paypalSandbox, podio, railway, reddit, resend, roblox, salesforce, slack, spotify, strava, stripe, supabase, tiktok, tradeshift, tradeshiftBox, twitch, vercel, vipps, vippsSandbox, vk, webflow, wordpress, workos, x, yahoo, yammer, yandex, zoho, zoom.
     * @param success URL to redirect back to your app after a successful login attempt.  Only URLs from hostnames in your project's platform list are allowed. This requirement helps to prevent an [open redirect](https://cheatsheetseries.owasp.org/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.html) attack against your project API.
     * @param failure URL to redirect back to your app after a failed login attempt.  Only URLs from hostnames in your project's platform list are allowed. This requirement helps to prevent an [open redirect](https://cheatsheetseries.owasp.org/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.html) attack against your project API.
     * @param scopes A list of custom OAuth2 scopes. Check each provider internal docs for a list of supported scopes. Maximum of 100 scopes are allowed, each 4096 characters long.
     * @param state An opaque value your app generates and keeps, for example in a cookie. It is returned unchanged as the `state` query parameter on the success and failure URLs, so your app can check that the sign-in it receives is one it started. Printable ASCII only (RFC 6749 Appendix A.5). Max length: 256 chars.
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createOAuth2Session(
        activity: ComponentActivity,
        provider: io.appwrite.enums.OAuthProvider,
        success: String? = null,
        failure: String? = null,
        scopes: List<String>? = null,
        state: String? = null,
    ) {
        val apiPath = ("/account/sessions/oauth2/{provider}"
            .replace("{provider}", Client.encodePath(provider.value))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "success" to success,
            "failure" to failure,
            "scopes" to scopes,
            "state" to state,
            "project" to client.config["project"],
        )
        client.config["environment"]?.takeIf { it.isNotEmpty() }?.let { apiParams["environment"] = it }
        // Both flows sign in through a token, so the success URL can be any scheme the app handles
        val callbackUrl = (apiParams["success"] as? String)?.takeIf { it.isNotEmpty() }
            ?: "appwrite-callback-${client.config["project"]}://"
        apiParams["success"] = callbackUrl
        apiParams["failure"] = callbackUrl
        val apiQuery = mutableListOf<String>()
        apiParams.forEach {
            when (it.value) {
                null -> {
                    return@forEach
                }
                is List<*> -> {
                    (it.value as List<*>).forEach { v ->
                        apiQuery.add("${Uri.encode(it.key)}[]=${Uri.encode(v.toString())}")
                    }
                }
                else -> {
                    apiQuery.add("${Uri.encode(it.key)}=${Uri.encode(it.value.toString())}")
                }
            }
        }

        val apiUrl = Uri.parse(
            "${client.endpoint}${apiPath.replace("/account/sessions/oauth2/", "/account/tokens/oauth2/")}?${apiQuery.joinToString("&")}"
        )

        val resultUrl = Uri.parse(
            WebAuthComponent.authenticate(activity, apiUrl, callbackUrl.substringBefore(":"))
        )
        val tokenId = resultUrl.getQueryParameter("tokenId")
        val secret = resultUrl.getQueryParameter("secret")
        if (tokenId == null || secret == null) {
            val error = resultUrl.getQueryParameter("error")
            val parsed = runCatching { error?.fromJson<Map<String, Any?>>() }.getOrNull()
            throw AppwriteException(
                parsed?.get("message")?.toString() ?: error ?: "Invalid OAuth2 Response. Token ID and Secret not available.",
                (parsed?.get("code") as? Number)?.toInt(),
                parsed?.get("type")?.toString(),
                error,
            )
        }
        client.callSignedOut(
            "POST",
            "/account/sessions/token",
            mapOf(
                "X-Appwrite-Project" to client.config["project"].orEmpty(),
                "content-type" to "application/json",
            ),
            mapOf("tokenId" to tokenId, "secret" to secret),
            responseType = Any::class.java,
        )
    }

    /**
     * Use this endpoint to create a session from token. Provide the **userId** and **secret** parameters from the successful response of authentication flows initiated by token creation. For example, magic URL and phone login. The **userId** can be the account's ID, or the `$id` of the token a token creation method returned. A secret only works with its own token, or with the account's ID.
     *
     * @param userId User ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param secret Valid verification token.
     * @return [io.appwrite.models.Session]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.6.0. Please use `Account.createSession` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.createSession")
    )
    @Throws(AppwriteException::class)
    suspend fun updatePhoneSession(
        userId: String,
        secret: String,
    ): io.appwrite.models.Session {
        val apiPath = "/account/sessions/phone"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "secret" to secret,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Sign in through one of a team's identity providers, as listed by `listSSOProviders` for the user's email. The user is redirected to the identity provider and back to the success or failure URL, as with an OAuth2 session, and joins the team with the identity provider's roles. In the Console the team is an organization.
     *
     * @param providerId ID of the identity provider to sign in through, from `listSSOProviders`.
     * @param success URL to redirect back to after a successful sign-in.
     * @param failure URL to redirect back to after a failed sign-in.
     * @param state An opaque value your app generates and keeps, for example in a cookie. It is returned unchanged as the `state` query parameter on the success and failure URLs, so your app can check that the sign-in it receives is one it started. Printable ASCII only. Max length: 256 chars.
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSSOSession(
        activity: ComponentActivity,
        providerId: String,
        success: String? = null,
        failure: String? = null,
        state: String? = null,
    ) {
        val apiPath = "/account/sessions/sso"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "success" to success,
            "failure" to failure,
            "state" to state,
            "project" to client.config["project"],
        )
        client.config["environment"]?.takeIf { it.isNotEmpty() }?.let { apiParams["environment"] = it }
        // Both flows sign in through a token, so the success URL can be any scheme the app handles
        val callbackUrl = (apiParams["success"] as? String)?.takeIf { it.isNotEmpty() }
            ?: "appwrite-callback-${client.config["project"]}://"
        apiParams["success"] = callbackUrl
        apiParams["failure"] = callbackUrl
        val apiQuery = mutableListOf<String>()
        apiParams.forEach {
            when (it.value) {
                null -> {
                    return@forEach
                }
                is List<*> -> {
                    (it.value as List<*>).forEach { v ->
                        apiQuery.add("${Uri.encode(it.key)}[]=${Uri.encode(v.toString())}")
                    }
                }
                else -> {
                    apiQuery.add("${Uri.encode(it.key)}=${Uri.encode(it.value.toString())}")
                }
            }
        }

        val apiUrl = Uri.parse(
            "${client.endpoint}${apiPath.replace("/account/sessions/", "/account/tokens/")}?${apiQuery.joinToString("&")}"
        )

        val resultUrl = Uri.parse(
            WebAuthComponent.authenticate(activity, apiUrl, callbackUrl.substringBefore(":"))
        )
        val tokenId = resultUrl.getQueryParameter("tokenId")
        val secret = resultUrl.getQueryParameter("secret")
        if (tokenId == null || secret == null) {
            val error = resultUrl.getQueryParameter("error")
            val parsed = runCatching { error?.fromJson<Map<String, Any?>>() }.getOrNull()
            throw AppwriteException(
                parsed?.get("message")?.toString() ?: error ?: "Invalid OAuth2 Response. Token ID and Secret not available.",
                (parsed?.get("code") as? Number)?.toInt(),
                parsed?.get("type")?.toString(),
                error,
            )
        }
        client.callSignedOut(
            "POST",
            "/account/sessions/token",
            mapOf(
                "X-Appwrite-Project" to client.config["project"].orEmpty(),
                "content-type" to "application/json",
            ),
            mapOf("tokenId" to tokenId, "secret" to secret),
            responseType = Any::class.java,
        )
    }

    /**
     * Use this endpoint to create a session from token. Provide the **tokenId** and **secret** parameters from authentication flows initiated by token creation: the token's `$id` from email and phone token creation, or the `tokenId` and `secret` query parameters a magic URL or OAuth2 token redirect adds. A secret only works with its own token. **tokenId** replaces the earlier **userId** parameter, which the API still accepts in its place.
     *
     * @param tokenId Token ID: the `$id` of the token a token creation method returned, or the `tokenId` query parameter of a magic URL or OAuth2 token redirect.
     * @param secret Secret of a token generated by login methods. For example, the `createMagicURLToken` or `createPhoneToken` methods.
     * @return [io.appwrite.models.Session]
     */
    @Throws(AppwriteException::class)
    suspend fun createSession(
        tokenId: String,
        secret: String,
    ): io.appwrite.models.Session {
        val apiPath = "/account/sessions/token"
        val apiParams = mutableMapOf<String, Any?>(
            "tokenId" to tokenId,
            "secret" to secret,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to get a logged in user's session using a Session ID. Inputting 'current' will return the current session being used.
     *
     * @param sessionId Session ID. Use the string 'current' to get the current device session.
     * @return [io.appwrite.models.Session]
     */
    @Throws(AppwriteException::class)
    suspend fun getSession(
        sessionId: String,
    ): io.appwrite.models.Session {
        if (sessionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sessionId\"")
        }
        val apiPath = ("/account/sessions/{sessionId}"
            .replace("{sessionId}", Client.encodePath(sessionId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to extend a session's length. Extending a session is useful when session expiry is short. If the session was created using an OAuth provider, this endpoint refreshes the access token from the provider.
     *
     * @param sessionId Session ID. Use the string 'current' to update the current device session.
     * @return [io.appwrite.models.Session]
     */
    @Throws(AppwriteException::class)
    suspend fun updateSession(
        sessionId: String,
    ): io.appwrite.models.Session {
        if (sessionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sessionId\"")
        }
        val apiPath = ("/account/sessions/{sessionId}"
            .replace("{sessionId}", Client.encodePath(sessionId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Session = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Session.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Session::class.java,
            converter,
        )
    }

    /**
     * Logout the user. Use 'current' as the session ID to logout on this device, use a session ID to logout on another device. If you're looking to logout the user on all devices, use [Delete Sessions](https://appwrite.io/docs/references/cloud/client-web/account#deleteSessions) instead.
     *
     * @param sessionId Session ID. Use the string 'current' to delete the current device session.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteSession(
        sessionId: String,
    ): Any {
        if (sessionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sessionId\"")
        }
        val apiPath = ("/account/sessions/{sessionId}"
            .replace("{sessionId}", Client.encodePath(sessionId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Block the currently logged in user account. Behind the scene, the user record is not deleted but permanently blocked from any access. To completely delete a user, use the Users API instead.
     *
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateStatus(
        nestedType: Class<T>,
    ): io.appwrite.models.User<T> {
        val apiPath = "/account/status"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.User<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.User.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Block the currently logged in user account. Behind the scene, the user record is not deleted but permanently blocked from any access. To completely delete a user, use the Users API instead.
     *
     * @return [io.appwrite.models.User<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateStatus(): io.appwrite.models.User<Map<String, Any>> = updateStatus(
        nestedType = classOf(),
    )

    /**
     * Use this endpoint to register a device for push notifications. Provide a target ID (custom or generated using ID.unique()), a device identifier (usually a device token), and optionally specify which provider should send notifications to this target. The target is automatically linked to the current session and includes device information like brand and model. A session holds one push target per provider, so if one already exists this endpoint updates and returns that target instead of creating a second one, and a device that rotates its token is never notified twice.
     *
     * @param targetId Target ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param identifier The target identifier (token, email, phone etc.)
     * @param providerId Provider ID. Message will be sent to this target from the specified provider ID. If no provider ID is set the first setup provider will be used.
     * @param bundleId App bundle ID of the device registering an APNs token. Without `providerId`, routes the target to the enabled APNs provider for this bundle ID and `environment`.
     * @param environment APNs environment the token belongs to, `sandbox` or `production`. Used with `bundleId`.
     * @return [io.appwrite.models.Target]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createPushTarget(
        targetId: String,
        identifier: String,
        providerId: String? = null,
        bundleId: String? = null,
        environment: String? = null,
    ): io.appwrite.models.Target {
        val apiPath = "/account/targets/push"
        val apiParams = mutableMapOf<String, Any?>(
            "targetId" to targetId,
            "identifier" to identifier,
            "providerId" to providerId,
            "bundleId" to bundleId,
            "environment" to environment,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Target = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Target.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Target::class.java,
            converter,
        )
    }

    /**
     * Update the currently logged in user's push notification target. You can modify the target's identifier (device token) and provider ID (token, email, phone etc.). The target must exist and belong to the current user. If you change the provider ID, notifications will be sent through the new messaging provider instead.
     *
     * @param targetId Target ID.
     * @param identifier The target identifier (token, email, phone etc.)
     * @param bundleId App bundle ID of the device registering an APNs token. Routes an APNs target to the enabled APNs provider for this bundle ID and `environment`.
     * @param environment APNs environment the token belongs to, `sandbox` or `production`. Used with `bundleId`.
     * @return [io.appwrite.models.Target]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updatePushTarget(
        targetId: String,
        identifier: String,
        bundleId: String? = null,
        environment: String? = null,
    ): io.appwrite.models.Target {
        if (targetId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"targetId\"")
        }
        val apiPath = ("/account/targets/{targetId}/push"
            .replace("{targetId}", Client.encodePath(targetId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "identifier" to identifier,
            "bundleId" to bundleId,
            "environment" to environment,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Target = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Target.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Target::class.java,
            converter,
        )
    }

    /**
     * Delete a push notification target for the currently logged in user. After deletion, the device will no longer receive push notifications. The target must exist and belong to the current user.
     *
     * @param targetId Target ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deletePushTarget(
        targetId: String,
    ): Any {
        if (targetId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"targetId\"")
        }
        val apiPath = ("/account/targets/{targetId}/push"
            .replace("{targetId}", Client.encodePath(targetId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Sends the user an email with a secret key for creating a session. If the email address has never been used, a **new account is created** using the provided `userId`. Otherwise, the existing account keeps its own ID, and the response doesn't reveal whether the address has an account. Then, the user will receive an email with the one-time password. Pass the returned token's `$id` as **tokenId**, with the secret, in a request to the [POST /v1/account/sessions/token](https://appwrite.io/docs/references/cloud/client-web/account#createSession) endpoint to complete the login process. The secret sent to the user's email is valid for 15 minutes.
     *
     * A user is limited to 10 active sessions at a time by default. [Learn more about session limits](https://appwrite.io/docs/authentication-security#limits).
     *
     *
     * @param userId ID for a new account: if the email address has never been used, a new account is created with this ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars. If the address already has an account, it keeps its own ID. Either way, pass the returned token's `$id` as tokenId to createSession.
     * @param email User email.
     * @param phrase Toggle for security phrase. If enabled, email will be send with a randomly generated phrase and the phrase will also be included in the response. Confirming phrases match increases the security of your authentication flow.
     * @return [io.appwrite.models.Token]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createEmailToken(
        userId: String,
        email: String,
        phrase: Boolean? = null,
    ): io.appwrite.models.Token {
        val apiPath = "/account/tokens/email"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "email" to email,
            "phrase" to phrase,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Sends the user an email with a secret key for creating a session. If the email address has never been used, a new user is created with the provided `userId`. Otherwise, the existing account keeps its own ID, and the response doesn't reveal whether the address has an account. When the user clicks the link in the email, the user is redirected back to the URL you provided with the `tokenId` and `secret` values attached to the URL query string. Pass them as **tokenId** and **secret** to submit a request to the [POST /v1/account/sessions/token](https://appwrite.io/docs/references/cloud/client-web/account#createSession) endpoint to complete the login process. The link sent to the user's email address is valid for 1 hour.
     *
     * A user is limited to 10 active sessions at a time by default. [Learn more about session limits](https://appwrite.io/docs/authentication-security#limits).
     *
     *
     * @param userId ID for a new account: if the email address has never been used, a new account is created with this ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars. If the address already has an account, it keeps its own ID. The link sent to the user carries tokenId and secret for createSession.
     * @param email User email.
     * @param url URL to redirect the user back to your app from the magic URL login. Only URLs from hostnames in your project platform list are allowed. This requirement helps to prevent an [open redirect](https://cheatsheetseries.owasp.org/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.html) attack against your project API.
     * @param phrase Toggle for security phrase. If enabled, email will be send with a randomly generated phrase and the phrase will also be included in the response. Confirming phrases match increases the security of your authentication flow.
     * @return [io.appwrite.models.Token]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createMagicURLToken(
        userId: String,
        email: String,
        url: String? = null,
        phrase: Boolean? = null,
    ): io.appwrite.models.Token {
        val apiPath = "/account/tokens/magic-url"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "email" to email,
            "url" to url,
            "phrase" to phrase,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Allow the user to login to their account using the OAuth2 provider of their choice. Each OAuth2 provider should be enabled from the Appwrite console first. Use the success and failure arguments to provide a redirect URL's back to your app when login is completed.
     *
     * If authentication succeeds, the `tokenId` and `secret` of a token will be appended to the success URL as query parameters. Pass them as **tokenId** and **secret** to the [Create session](https://appwrite.io/docs/references/cloud/client-web/account#createSession) endpoint to create a new session.
     *
     * If there is already an active session, the OAuth2 identity is attached to the logged-in account and that session stays active until the token is exchanged for a new one.
     *
     * A user is limited to 10 active sessions at a time by default. [Learn more about session limits](https://appwrite.io/docs/authentication-security#limits).
     *
     * @param provider OAuth2 Provider. Currently, supported providers are: amazon, apple, appwrite, atlassian, auth0, authentik, autodesk, bird, bitbucket, bitly, box, clerk, cloudflare, dailymotion, discord, disqus, dropbox, etsy, facebook, figma, fusionauth, github, gitlab, google, huggingface, instagram, kakao, keycloak, kick, line, linear, linkedin, microsoft, naver, netlify, notion, oidc, okta, patreon, paypal, paypalSandbox, podio, railway, reddit, resend, roblox, salesforce, slack, spotify, strava, stripe, supabase, tiktok, tradeshift, tradeshiftBox, twitch, vercel, vipps, vippsSandbox, vk, webflow, wordpress, workos, x, yahoo, yammer, yandex, zoho, zoom.
     * @param success URL to redirect back to your app after a successful login attempt.  Only URLs from hostnames in your project's platform list are allowed. This requirement helps to prevent an [open redirect](https://cheatsheetseries.owasp.org/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.html) attack against your project API.
     * @param failure URL to redirect back to your app after a failed login attempt.  Only URLs from hostnames in your project's platform list are allowed. This requirement helps to prevent an [open redirect](https://cheatsheetseries.owasp.org/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.html) attack against your project API.
     * @param scopes A list of custom OAuth2 scopes. Check each provider internal docs for a list of supported scopes. Maximum of 100 scopes are allowed, each 4096 characters long.
     * @param state An opaque value your app generates and keeps, for example in a cookie. It is returned unchanged as the `state` query parameter on the success and failure URLs, so your app can check that the sign-in it receives is one it started. Printable ASCII only (RFC 6749 Appendix A.5). Max length: 256 chars.
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createOAuth2Token(
        activity: ComponentActivity,
        provider: io.appwrite.enums.OAuthProvider,
        success: String? = null,
        failure: String? = null,
        scopes: List<String>? = null,
        state: String? = null,
    ) {
        val apiPath = ("/account/tokens/oauth2/{provider}"
            .replace("{provider}", Client.encodePath(provider.value))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "success" to success,
            "failure" to failure,
            "scopes" to scopes,
            "state" to state,
            "project" to client.config["project"],
        )
        client.config["environment"]?.takeIf { it.isNotEmpty() }?.let { apiParams["environment"] = it }
        // Both flows sign in through a token, so the success URL can be any scheme the app handles
        val callbackUrl = (apiParams["success"] as? String)?.takeIf { it.isNotEmpty() }
            ?: "appwrite-callback-${client.config["project"]}://"
        apiParams["success"] = callbackUrl
        apiParams["failure"] = callbackUrl
        val apiQuery = mutableListOf<String>()
        apiParams.forEach {
            when (it.value) {
                null -> {
                    return@forEach
                }
                is List<*> -> {
                    (it.value as List<*>).forEach { v ->
                        apiQuery.add("${Uri.encode(it.key)}[]=${Uri.encode(v.toString())}")
                    }
                }
                else -> {
                    apiQuery.add("${Uri.encode(it.key)}=${Uri.encode(it.value.toString())}")
                }
            }
        }

        val apiUrl = Uri.parse(
            "${client.endpoint}${apiPath.replace("/account/sessions/oauth2/", "/account/tokens/oauth2/")}?${apiQuery.joinToString("&")}"
        )

        val resultUrl = Uri.parse(
            WebAuthComponent.authenticate(activity, apiUrl, callbackUrl.substringBefore(":"))
        )
        val tokenId = resultUrl.getQueryParameter("tokenId")
        val secret = resultUrl.getQueryParameter("secret")
        if (tokenId == null || secret == null) {
            val error = resultUrl.getQueryParameter("error")
            val parsed = runCatching { error?.fromJson<Map<String, Any?>>() }.getOrNull()
            throw AppwriteException(
                parsed?.get("message")?.toString() ?: error ?: "Invalid OAuth2 Response. Token ID and Secret not available.",
                (parsed?.get("code") as? Number)?.toInt(),
                parsed?.get("type")?.toString(),
                error,
            )
        }
        client.callSignedOut(
            "POST",
            "/account/sessions/token",
            mapOf(
                "X-Appwrite-Project" to client.config["project"].orEmpty(),
                "content-type" to "application/json",
            ),
            mapOf("tokenId" to tokenId, "secret" to secret),
            responseType = Any::class.java,
        )
    }

    /**
     * Start signing in with a passkey. No email or user ID is needed: pass the returned `publicKey` options to `navigator.credentials.get()` and the user picks one of their passkeys. Then call [Update passkey token](/docs/references/cloud/client-web/account#updatePasskeyToken) with the credential to receive a token, and exchange it with [Create session](/docs/references/cloud/client-web/account#createSession). The challenge expires after 5 minutes.
     *
     * @return [io.appwrite.models.PasskeyChallenge]
     */
    @Throws(AppwriteException::class)
    suspend fun createPasskeyToken(): io.appwrite.models.PasskeyChallenge {
        val apiPath = "/account/tokens/passkey"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PasskeyChallenge = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.PasskeyChallenge.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PasskeyChallenge::class.java,
            converter,
        )
    }

    /**
     * Complete a passkey sign-in started with [Create passkey token](/docs/references/cloud/client-web/account#createPasskeyToken). Pass the challenge ID and the JSON form of the credential returned by `navigator.credentials.get()`, for example `credential.toJSON()`. The returned token includes its secret and expires after 1 minute: exchange it for a session with [Create session](/docs/references/cloud/client-web/account#createSession). Passkeys require user verification, so the session also satisfies MFA. Each challenge can only be used once.
     *
     * @param challengeId Challenge ID returned by createPasskeyToken.
     * @param credential Authentication credential returned by the authenticator, in the JSON form produced by `PublicKeyCredential.toJSON()`.
     * @return [io.appwrite.models.TokenSecret]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePasskeyToken(
        challengeId: String,
        credential: Map<String, Any?>,
    ): io.appwrite.models.TokenSecret {
        val apiPath = "/account/tokens/passkey"
        val apiParams = mutableMapOf<String, Any?>(
            "challengeId" to challengeId,
            "credential" to credential,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.TokenSecret = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.TokenSecret.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.TokenSecret::class.java,
            converter,
        )
    }

    /**
     * Sends the user an SMS with a secret key for creating a session. If the phone number has never been used, a new user is created with the provided `userId`. Otherwise, the existing account keeps its own ID, and the response doesn't reveal whether the number has an account. Pass the returned token's `$id` as **tokenId**, with the secret, in a request to the [POST /v1/account/sessions/token](https://appwrite.io/docs/references/cloud/client-web/account#createSession) endpoint to complete the login process. The secret sent to the user's phone is valid for 15 minutes.
     *
     * A user is limited to 10 active sessions at a time by default. [Learn more about session limits](https://appwrite.io/docs/authentication-security#limits).
     *
     * @param userId ID for a new account: if the phone number has never been used, a new account is created with this ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars. If the number already has an account, it keeps its own ID. Either way, pass the returned token's `$id` as tokenId to createSession.
     * @param phone Phone number. Format this number with a leading '+' and a country code, e.g., +16175551212.
     * @return [io.appwrite.models.Token]
     */
    @Throws(AppwriteException::class)
    suspend fun createPhoneToken(
        userId: String,
        phone: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/tokens/phone"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "phone" to phone,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Sign in through one of a team's identity providers, as listed by `listSSOProviders` for the user's email, from an app that keeps the session itself, such as one rendered on a server. The user is redirected to the identity provider and back to the success URL with the `tokenId` and `secret` query parameters, which you pass to `createSession` to get the session, as with an OAuth2 token. The user joins the team with the identity provider's roles. In the Console the team is an organization.
     *
     * @param providerId ID of the identity provider to sign in through, from `listSSOProviders`.
     * @param success URL to redirect back to after a successful sign-in. The `tokenId` and `secret` query parameters are added to it.
     * @param failure URL to redirect back to after a failed sign-in.
     * @param state An opaque value your app generates and keeps, for example in a cookie. It is returned unchanged as the `state` query parameter on the success and failure URLs, so your app can check that the sign-in it receives is one it started. Printable ASCII only. Max length: 256 chars.
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSSOToken(
        activity: ComponentActivity,
        providerId: String,
        success: String? = null,
        failure: String? = null,
        state: String? = null,
    ) {
        val apiPath = "/account/tokens/sso"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "success" to success,
            "failure" to failure,
            "state" to state,
            "project" to client.config["project"],
        )
        client.config["environment"]?.takeIf { it.isNotEmpty() }?.let { apiParams["environment"] = it }
        // Both flows sign in through a token, so the success URL can be any scheme the app handles
        val callbackUrl = (apiParams["success"] as? String)?.takeIf { it.isNotEmpty() }
            ?: "appwrite-callback-${client.config["project"]}://"
        apiParams["success"] = callbackUrl
        apiParams["failure"] = callbackUrl
        val apiQuery = mutableListOf<String>()
        apiParams.forEach {
            when (it.value) {
                null -> {
                    return@forEach
                }
                is List<*> -> {
                    (it.value as List<*>).forEach { v ->
                        apiQuery.add("${Uri.encode(it.key)}[]=${Uri.encode(v.toString())}")
                    }
                }
                else -> {
                    apiQuery.add("${Uri.encode(it.key)}=${Uri.encode(it.value.toString())}")
                }
            }
        }

        val apiUrl = Uri.parse(
            "${client.endpoint}${apiPath.replace("/account/sessions/", "/account/tokens/")}?${apiQuery.joinToString("&")}"
        )

        val resultUrl = Uri.parse(
            WebAuthComponent.authenticate(activity, apiUrl, callbackUrl.substringBefore(":"))
        )
        val tokenId = resultUrl.getQueryParameter("tokenId")
        val secret = resultUrl.getQueryParameter("secret")
        if (tokenId == null || secret == null) {
            val error = resultUrl.getQueryParameter("error")
            val parsed = runCatching { error?.fromJson<Map<String, Any?>>() }.getOrNull()
            throw AppwriteException(
                parsed?.get("message")?.toString() ?: error ?: "Invalid OAuth2 Response. Token ID and Secret not available.",
                (parsed?.get("code") as? Number)?.toInt(),
                parsed?.get("type")?.toString(),
                error,
            )
        }
        client.callSignedOut(
            "POST",
            "/account/sessions/token",
            mapOf(
                "X-Appwrite-Project" to client.config["project"].orEmpty(),
                "content-type" to "application/json",
            ),
            mapOf("tokenId" to tokenId, "secret" to secret),
            responseType = Any::class.java,
        )
    }

    /**
     * Use this endpoint to send a verification message to your user email address to confirm they are the valid owners of that address. Both the **userId** and **secret** arguments will be passed as query parameters to the URL you have provided to be attached to the verification email. The provided URL should redirect the user back to your app and allow you to complete the verification process by verifying both the **userId** and **secret** parameters. Learn more about how to [complete the verification process](https://appwrite.io/docs/references/cloud/client-web/account#updateVerification). The verification link sent to the user's email address is valid for 7 days.
     *
     * Please note that in order to avoid a [Redirect Attack](https://github.com/OWASP/CheatSheetSeries/blob/master/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.md), the only valid redirect URLs are the ones from domains you have set when adding your platforms in the console interface.
     *
     *
     * @param url URL to redirect the user back to your app from the verification email. Only URLs from hostnames in your project platform list are allowed. This requirement helps to prevent an [open redirect](https://cheatsheetseries.owasp.org/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.html) attack against your project API.
     * @return [io.appwrite.models.Token]
     */
    @Throws(AppwriteException::class)
    suspend fun createEmailVerification(
        url: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/verifications/email"
        val apiParams = mutableMapOf<String, Any?>(
            "url" to url,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to send a verification message to your user email address to confirm they are the valid owners of that address. Both the **userId** and **secret** arguments will be passed as query parameters to the URL you have provided to be attached to the verification email. The provided URL should redirect the user back to your app and allow you to complete the verification process by verifying both the **userId** and **secret** parameters. Learn more about how to [complete the verification process](https://appwrite.io/docs/references/cloud/client-web/account#updateVerification). The verification link sent to the user's email address is valid for 7 days.
     *
     * Please note that in order to avoid a [Redirect Attack](https://github.com/OWASP/CheatSheetSeries/blob/master/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.md), the only valid redirect URLs are the ones from domains you have set when adding your platforms in the console interface.
     *
     *
     * @param url URL to redirect the user back to your app from the verification email. Only URLs from hostnames in your project platform list are allowed. This requirement helps to prevent an [open redirect](https://cheatsheetseries.owasp.org/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.html) attack against your project API.
     * @return [io.appwrite.models.Token]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.createEmailVerification` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.createEmailVerification")
    )
    @Throws(AppwriteException::class)
    suspend fun createVerification(
        url: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/verifications/email"
        val apiParams = mutableMapOf<String, Any?>(
            "url" to url,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to complete the user email verification process. Use both the **userId** and **secret** parameters that were attached to your app URL to verify the user email ownership. If confirmed this route will return a 200 status code.
     *
     * @param userId User ID.
     * @param secret Valid verification token.
     * @return [io.appwrite.models.Token]
     */
    @Throws(AppwriteException::class)
    suspend fun updateEmailVerification(
        userId: String,
        secret: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/verifications/email"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "secret" to secret,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to complete the user email verification process. Use both the **userId** and **secret** parameters that were attached to your app URL to verify the user email ownership. If confirmed this route will return a 200 status code.
     *
     * @param userId User ID.
     * @param secret Valid verification token.
     * @return [io.appwrite.models.Token]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Account.updateEmailVerification` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Account.updateEmailVerification")
    )
    @Throws(AppwriteException::class)
    suspend fun updateVerification(
        userId: String,
        secret: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/verifications/email"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "secret" to secret,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to send a 6-digit verification code to the currently logged in user's email address. Unlike [createEmailVerification](https://appwrite.io/docs/references/cloud/client-web/account#createEmailVerification), this method requires no redirect URL, which makes it suitable for mobile and desktop apps that cannot host a verification page. Learn more about how to [complete the verification process](https://appwrite.io/docs/references/cloud/client-web/account#updateEmailVerificationOTP). The code sent to the user's email address is valid for 15 minutes.
     *
     * Enable the **phrase** parameter to include a randomly generated security phrase in both the email and the response. Showing that phrase in your app lets the user confirm the email genuinely came from your request, which helps protect against phishing.
     *
     *
     * @param phrase Toggle for security phrase. If enabled, email will be sent with a randomly generated phrase and the phrase will also be included in the response. Confirming phrases match increases the security of your authentication flow.
     * @return [io.appwrite.models.Token]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createEmailVerificationOTP(
        phrase: Boolean? = null,
    ): io.appwrite.models.Token {
        val apiPath = "/account/verifications/email/otp"
        val apiParams = mutableMapOf<String, Any?>(
            "phrase" to phrase,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to complete the user email verification process using the 6-digit code that was emailed by [createEmailVerificationOTP](https://appwrite.io/docs/references/cloud/client-web/account#createEmailVerificationOTP). Pass the **userId** of the user being verified along with the **secret** code from the email. If confirmed, this route will return a 200 status code and the code is consumed.
     *
     *
     * @param userId User ID.
     * @param secret Valid verification OTP code.
     * @return [io.appwrite.models.Token]
     */
    @Throws(AppwriteException::class)
    suspend fun updateEmailVerificationOTP(
        userId: String,
        secret: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/verifications/email/otp"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "secret" to secret,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to send a verification SMS to the currently logged in user. This endpoint is meant for use after updating a user's phone number using the [accountUpdatePhone](https://appwrite.io/docs/references/cloud/client-web/account#updatePhone) endpoint. Learn more about how to [complete the verification process](https://appwrite.io/docs/references/cloud/client-web/account#updatePhoneVerification). The verification code sent to the user's phone number is valid for 15 minutes.
     *
     * @return [io.appwrite.models.Token]
     */
    @Throws(AppwriteException::class)
    suspend fun createPhoneVerification(): io.appwrite.models.Token {
        val apiPath = "/account/verifications/phone"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * Use this endpoint to complete the user phone verification process. Use the **userId** and **secret** that were sent to your user's phone number to verify the user email ownership. If confirmed this route will return a 200 status code.
     *
     * @param userId User ID.
     * @param secret Valid verification token.
     * @return [io.appwrite.models.Token]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePhoneVerification(
        userId: String,
        secret: String,
    ): io.appwrite.models.Token {
        val apiPath = "/account/verifications/phone"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "secret" to secret,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Token = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Token.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Token::class.java,
            converter,
        )
    }

    /**
     * List the identity providers the user can sign in through, from their email: the enabled identity providers of the team that verified the email's domain. Pass the chosen identity provider's ID to `createSSOToken`, or to `createSSOSession` in an app that runs in the browser.
     *
     * @param email Email of the person signing in. Its domain picks the organization.
     * @return [io.appwrite.models.SsoSignInProviderList]
     */
    @Throws(AppwriteException::class)
    suspend fun listSSOProviders(
        email: String,
    ): io.appwrite.models.SsoSignInProviderList {
        val apiPath = "/account/sessions/sso/providers"
        val apiParams = mutableMapOf<String, Any?>(
            "email" to email,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SsoSignInProviderList = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.SsoSignInProviderList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SsoSignInProviderList::class.java,
            converter,
        )
    }
}
