package io.appwrite.services

import android.net.Uri
import io.appwrite.Client
import io.appwrite.Service
import io.appwrite.exceptions.AppwriteException
import io.appwrite.extensions.classOf
import io.appwrite.models.*
import java.io.File

/**
 * The Teams service allows you to group users of your project and to enable them to share read and write access to your project resources
 */
class Teams(client: Client) : Service(client) {
    /**
     * Get a list of all the teams in which the current user is a member. You can use the parameters to filter your results.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, total, billingPlan
     * @param search Search term to filter your list results. Max length: 256 chars.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.TeamList<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> list(
        queries: List<String>? = null,
        search: String? = null,
        total: Boolean? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.TeamList<T> {
        val apiPath = "/teams"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "search" to search,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.TeamList<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.TeamList.from(map = it as Map<String, Any>, nestedType)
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
     * Get a list of all the teams in which the current user is a member. You can use the parameters to filter your results.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, total, billingPlan
     * @param search Search term to filter your list results. Max length: 256 chars.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.TeamList<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun list(
        queries: List<String>? = null,
        search: String? = null,
        total: Boolean? = null,
    ): io.appwrite.models.TeamList<Map<String, Any>> = list(
        queries,
        search,
        total,
        nestedType = classOf(),
    )

    /**
     * Create a new team. The user who creates the team will automatically be assigned as the owner of the team. Only the users with the owner role can invite new members, add new owners and delete or update the team.
     *
     * @param teamId Team ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Team name. Max length: 128 chars.
     * @param roles Array of strings. Use this param to set the roles in the team for the user who created it. The default role is **owner**. A role can be any string. Learn more about [roles and permissions](https://appwrite.io/docs/permissions). Maximum of 100 roles are allowed, each 81 characters long.
     * @return [io.appwrite.models.Team<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> create(
        teamId: String,
        name: String,
        roles: List<String>? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Team<T> {
        val apiPath = "/teams"
        val apiParams = mutableMapOf<String, Any?>(
            "teamId" to teamId,
            "name" to name,
            "roles" to roles,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Team<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Team.from(map = it as Map<String, Any>, nestedType)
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
     * Create a new team. The user who creates the team will automatically be assigned as the owner of the team. Only the users with the owner role can invite new members, add new owners and delete or update the team.
     *
     * @param teamId Team ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Team name. Max length: 128 chars.
     * @param roles Array of strings. Use this param to set the roles in the team for the user who created it. The default role is **owner**. A role can be any string. Learn more about [roles and permissions](https://appwrite.io/docs/permissions). Maximum of 100 roles are allowed, each 81 characters long.
     * @return [io.appwrite.models.Team<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun create(
        teamId: String,
        name: String,
        roles: List<String>? = null,
    ): io.appwrite.models.Team<Map<String, Any>> = create(
        teamId,
        name,
        roles,
        nestedType = classOf(),
    )

    /**
     * Get a team by its ID. All team members have read access for this resource.
     *
     * @param teamId Team ID.
     * @return [io.appwrite.models.Team<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> get(
        teamId: String,
        nestedType: Class<T>,
    ): io.appwrite.models.Team<T> {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}"
            .replace("{teamId}", Client.encodePath(teamId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Team<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Team.from(map = it as Map<String, Any>, nestedType)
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
     * Get a team by its ID. All team members have read access for this resource.
     *
     * @param teamId Team ID.
     * @return [io.appwrite.models.Team<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun get(
        teamId: String,
    ): io.appwrite.models.Team<Map<String, Any>> = get(
        teamId,
        nestedType = classOf(),
    )

    /**
     * Update the team's name by its unique ID.
     *
     * @param teamId Team ID.
     * @param name New team name. Max length: 128 chars.
     * @return [io.appwrite.models.Team<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateName(
        teamId: String,
        name: String,
        nestedType: Class<T>,
    ): io.appwrite.models.Team<T> {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}"
            .replace("{teamId}", Client.encodePath(teamId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Team<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Team.from(map = it as Map<String, Any>, nestedType)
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
     * Update the team's name by its unique ID.
     *
     * @param teamId Team ID.
     * @param name New team name. Max length: 128 chars.
     * @return [io.appwrite.models.Team<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateName(
        teamId: String,
        name: String,
    ): io.appwrite.models.Team<Map<String, Any>> = updateName(
        teamId,
        name,
        nestedType = classOf(),
    )

    /**
     * Delete a team using its ID. Only team members with the owner role can delete the team.
     *
     * @param teamId Team ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun delete(
        teamId: String,
    ): Any {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}"
            .replace("{teamId}", Client.encodePath(teamId))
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
     * List app installations on a team. Any team member can read installations.
     *
     * @param teamId Team ID.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.AppInstallationList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listInstallations(
        teamId: String,
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.AppInstallationList {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}/installations"
            .replace("{teamId}", Client.encodePath(teamId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.AppInstallationList = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.AppInstallationList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.AppInstallationList::class.java,
            converter,
        )
    }

    /**
     * Install an app on a team. When authenticated as a user, only team members with the owner role can install apps. Requests using an API key or in admin mode can install apps on any team. The installation is granted the scopes the app currently requests.
     *
     * @param teamId Team ID.
     * @param appId Application unique ID.
     * @param authorizationDetails Authorization details granted to the installation as a JSON array of objects, each with a `type` and app-defined fields. The Appwrite Console stores authorized project IDs here.
     * @return [io.appwrite.models.AppInstallation]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createInstallation(
        teamId: String,
        appId: String,
        authorizationDetails: String? = null,
    ): io.appwrite.models.AppInstallation {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}/installations"
            .replace("{teamId}", Client.encodePath(teamId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "appId" to appId,
            "authorizationDetails" to authorizationDetails,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.AppInstallation = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.AppInstallation.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.AppInstallation::class.java,
            converter,
        )
    }

    /**
     * Get an app installation on a team by its unique ID. Any team member can read installations.
     *
     * @param teamId Team ID.
     * @param installationId Installation unique ID.
     * @return [io.appwrite.models.AppInstallation]
     */
    @Throws(AppwriteException::class)
    suspend fun getInstallation(
        teamId: String,
        installationId: String,
    ): io.appwrite.models.AppInstallation {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        if (installationId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"installationId\"")
        }
        val apiPath = ("/teams/{teamId}/installations/{installationId}"
            .replace("{teamId}", Client.encodePath(teamId))
            .replace("{installationId}", Client.encodePath(installationId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.AppInstallation = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.AppInstallation.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.AppInstallation::class.java,
            converter,
        )
    }

    /**
     * Update an app installation on a team. Only team members with the owner role can update installations. The installation's granted scopes are refreshed to the scopes the app currently requests; previously issued installation access tokens are revoked.
     *
     * @param teamId Team ID.
     * @param installationId Installation unique ID.
     * @param authorizationDetails Authorization details granted to the installation as a JSON array of objects, each with a `type` and app-defined fields. Omit to keep the current value.
     * @return [io.appwrite.models.AppInstallation]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateInstallation(
        teamId: String,
        installationId: String,
        authorizationDetails: String? = null,
    ): io.appwrite.models.AppInstallation {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        if (installationId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"installationId\"")
        }
        val apiPath = ("/teams/{teamId}/installations/{installationId}"
            .replace("{teamId}", Client.encodePath(teamId))
            .replace("{installationId}", Client.encodePath(installationId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "authorizationDetails" to authorizationDetails,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.AppInstallation = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.AppInstallation.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.AppInstallation::class.java,
            converter,
        )
    }

    /**
     * Uninstall an app from a team by its installation ID. Only team members with the owner role can remove installations. Previously issued installation access tokens are revoked.
     *
     * @param teamId Team ID.
     * @param installationId Installation unique ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteInstallation(
        teamId: String,
        installationId: String,
    ): Any {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        if (installationId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"installationId\"")
        }
        val apiPath = ("/teams/{teamId}/installations/{installationId}"
            .replace("{teamId}", Client.encodePath(teamId))
            .replace("{installationId}", Client.encodePath(installationId))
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
     * Use this endpoint to list a team's members using the team's ID. All team members have read access to this endpoint. Hide sensitive attributes from the response by toggling membership privacy in the Console.
     *
     * @param teamId Team ID.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: userId, teamId, invited, joined, confirm, roles
     * @param search Search term to filter your list results. Max length: 256 chars.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.MembershipList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listMemberships(
        teamId: String,
        queries: List<String>? = null,
        search: String? = null,
        total: Boolean? = null,
    ): io.appwrite.models.MembershipList {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}/memberships"
            .replace("{teamId}", Client.encodePath(teamId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "search" to search,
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
     * Invite a new member to join your team. Provide an ID for existing users, or invite unregistered users using an email or phone number. If initiated from a Client SDK, Appwrite will send an email or sms with a link to join the team to the invited user, and an account will be created for them if one doesn't exist. If initiated from a Server SDK, the new member will be added automatically to the team.
     *
     * You only need to provide one of a user ID, email, or phone number. Appwrite will prioritize accepting the user ID > email > phone number if you provide more than one of these parameters.
     *
     * Use the `url` parameter to redirect the user from the invitation email to your app. After the user is redirected, use the [Update Team Membership Status](https://appwrite.io/docs/references/cloud/client-web/teams#updateMembershipStatus) endpoint to allow the user to accept the invitation to the team.
     *
     * Please note that to avoid a [Redirect Attack](https://github.com/OWASP/CheatSheetSeries/blob/master/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.md) Appwrite will accept the only redirect URLs under the domains you have added as a platform on the Appwrite Console.
     *
     *
     * @param teamId Team ID.
     * @param roles Array of strings. Use this param to set the user roles in the team. A role can be any string. Learn more about [roles and permissions](https://appwrite.io/docs/permissions). Maximum of 100 roles are allowed, each 81 characters long.
     * @param email Email of the new team member.
     * @param userId ID of the user to be added to a team.
     * @param phone Phone number. Format this number with a leading '+' and a country code, e.g., +16175551212.
     * @param url URL to redirect the user back to your app from the invitation email. This parameter is not required when an API key is supplied. Only URLs from hostnames in your project platform list are allowed. This requirement helps to prevent an [open redirect](https://cheatsheetseries.owasp.org/cheatsheets/Unvalidated_Redirects_and_Forwards_Cheat_Sheet.html) attack against your project API.
     * @param name Name of the new team member. Max length: 128 chars.
     * @param membershipId Membership ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @return [io.appwrite.models.Membership]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createMembership(
        teamId: String,
        roles: List<String>,
        email: String? = null,
        userId: String? = null,
        phone: String? = null,
        url: String? = null,
        name: String? = null,
        membershipId: String? = null,
    ): io.appwrite.models.Membership {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}/memberships"
            .replace("{teamId}", Client.encodePath(teamId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "email" to email,
            "userId" to userId,
            "phone" to phone,
            "roles" to roles,
            "url" to url,
            "name" to name,
            "membershipId" to membershipId,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Membership = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Membership.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Membership::class.java,
            converter,
        )
    }

    /**
     * Get a team member by the membership unique id. All team members have read access for this resource. Hide sensitive attributes from the response by toggling membership privacy in the Console.
     *
     * @param teamId Team ID.
     * @param membershipId Membership ID.
     * @return [io.appwrite.models.Membership]
     */
    @Throws(AppwriteException::class)
    suspend fun getMembership(
        teamId: String,
        membershipId: String,
    ): io.appwrite.models.Membership {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        if (membershipId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"membershipId\"")
        }
        val apiPath = ("/teams/{teamId}/memberships/{membershipId}"
            .replace("{teamId}", Client.encodePath(teamId))
            .replace("{membershipId}", Client.encodePath(membershipId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Membership = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Membership.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Membership::class.java,
            converter,
        )
    }

    /**
     * Modify the roles of a team member. Only team members with the owner role have access to this endpoint. Learn more about [roles and permissions](https://appwrite.io/docs/permissions).
     *
     *
     * @param teamId Team ID.
     * @param membershipId Membership ID.
     * @param roles An array of strings. Use this param to set the user's roles in the team. A role can be any string. Learn more about [roles and permissions](https://appwrite.io/docs/permissions). Maximum of 100 roles are allowed, each 81 characters long.
     * @return [io.appwrite.models.Membership]
     */
    @Throws(AppwriteException::class)
    suspend fun updateMembership(
        teamId: String,
        membershipId: String,
        roles: List<String>,
    ): io.appwrite.models.Membership {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        if (membershipId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"membershipId\"")
        }
        val apiPath = ("/teams/{teamId}/memberships/{membershipId}"
            .replace("{teamId}", Client.encodePath(teamId))
            .replace("{membershipId}", Client.encodePath(membershipId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "roles" to roles,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Membership = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Membership.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Membership::class.java,
            converter,
        )
    }

    /**
     * This endpoint allows a user to leave a team or for a team owner to delete the membership of any other team member. You can also use this endpoint to delete a user membership even if it is not accepted.
     *
     * @param teamId Team ID.
     * @param membershipId Membership ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteMembership(
        teamId: String,
        membershipId: String,
    ): Any {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        if (membershipId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"membershipId\"")
        }
        val apiPath = ("/teams/{teamId}/memberships/{membershipId}"
            .replace("{teamId}", Client.encodePath(teamId))
            .replace("{membershipId}", Client.encodePath(membershipId))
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
     * Use this endpoint to allow a user to accept an invitation to join a team after being redirected back to your app from the invitation email received by the user.
     *
     * If the request is successful, a session for the user is automatically created.
     *
     *
     * @param teamId Team ID.
     * @param membershipId Membership ID.
     * @param userId User ID.
     * @param secret Secret key.
     * @return [io.appwrite.models.Membership]
     */
    @Throws(AppwriteException::class)
    suspend fun updateMembershipStatus(
        teamId: String,
        membershipId: String,
        userId: String,
        secret: String,
    ): io.appwrite.models.Membership {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        if (membershipId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"membershipId\"")
        }
        val apiPath = ("/teams/{teamId}/memberships/{membershipId}/status"
            .replace("{teamId}", Client.encodePath(teamId))
            .replace("{membershipId}", Client.encodePath(membershipId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "secret" to secret,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Membership = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Membership.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Membership::class.java,
            converter,
        )
    }

    /**
     * Get the team's shared preferences by its unique ID. If a preference doesn't need to be shared by all team members, prefer storing them in [user preferences](https://appwrite.io/docs/references/cloud/client-web/account#getPrefs).
     *
     * @param teamId Team ID.
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> getPrefs(
        teamId: String,
        nestedType: Class<T>,
    ): io.appwrite.models.Preferences<T> {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}/prefs"
            .replace("{teamId}", Client.encodePath(teamId))
        )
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
     * Get the team's shared preferences by its unique ID. If a preference doesn't need to be shared by all team members, prefer storing them in [user preferences](https://appwrite.io/docs/references/cloud/client-web/account#getPrefs).
     *
     * @param teamId Team ID.
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun getPrefs(
        teamId: String,
    ): io.appwrite.models.Preferences<Map<String, Any>> = getPrefs(
        teamId,
        nestedType = classOf(),
    )

    /**
     * Update the team's preferences by its unique ID. The object you pass is stored as is and replaces any previous value. The maximum allowed prefs size is 64kB and throws an error if exceeded.
     *
     * @param teamId Team ID.
     * @param prefs Prefs key-value JSON object.
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updatePrefs(
        teamId: String,
        prefs: Map<String, Any?>,
        nestedType: Class<T>,
    ): io.appwrite.models.Preferences<T> {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}/prefs"
            .replace("{teamId}", Client.encodePath(teamId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "prefs" to prefs,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Preferences<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Preferences.from(map = it as Map<String, Any>, nestedType)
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
     * Update the team's preferences by its unique ID. The object you pass is stored as is and replaces any previous value. The maximum allowed prefs size is 64kB and throws an error if exceeded.
     *
     * @param teamId Team ID.
     * @param prefs Prefs key-value JSON object.
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePrefs(
        teamId: String,
        prefs: Map<String, Any?>,
    ): io.appwrite.models.Preferences<Map<String, Any>> = updatePrefs(
        teamId,
        prefs,
        nestedType = classOf(),
    )

    /**
     * Require single sign-on for a team, or stop requiring it. While required, members with an email on the team's verified domains can reach the team only on a session from single sign-on. Owners are never required: they can always sign in with any method, so a broken identity provider cannot lock the team out. Requiring it needs a verified domain and an enabled identity provider.
     *
     * @param teamId Team ID.
     * @param required Whether members on the team's verified domains must reach it through single sign-on. Owners are exempt and can always sign in with any method.
     * @param duration How long a single sign-on session reaches the team, in seconds, before the member has to sign in through single sign-on again. Minimum is 3600 seconds (1 hour), and maximum is 2592000 seconds (30 days). Pass 0 for no limit, which is the default for the teams of a project. An organization always has a limit, 86400 seconds (24 hours) by default. When omitted, the current value is kept.
     * @return [io.appwrite.models.Team<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updateSSORequired(
        teamId: String,
        required: Boolean,
        duration: Long? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Team<T> {
        if (teamId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"teamId\"")
        }
        val apiPath = ("/teams/{teamId}/sso/required"
            .replace("{teamId}", Client.encodePath(teamId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "required" to required,
            "duration" to duration,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Team<T> = {
            @Suppress("UNCHECKED_CAST")
            io.appwrite.models.Team.from(map = it as Map<String, Any>, nestedType)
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
     * Require single sign-on for a team, or stop requiring it. While required, members with an email on the team's verified domains can reach the team only on a session from single sign-on. Owners are never required: they can always sign in with any method, so a broken identity provider cannot lock the team out. Requiring it needs a verified domain and an enabled identity provider.
     *
     * @param teamId Team ID.
     * @param required Whether members on the team's verified domains must reach it through single sign-on. Owners are exempt and can always sign in with any method.
     * @param duration How long a single sign-on session reaches the team, in seconds, before the member has to sign in through single sign-on again. Minimum is 3600 seconds (1 hour), and maximum is 2592000 seconds (30 days). Pass 0 for no limit, which is the default for the teams of a project. An organization always has a limit, 86400 seconds (24 hours) by default. When omitted, the current value is kept.
     * @return [io.appwrite.models.Team<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateSSORequired(
        teamId: String,
        required: Boolean,
        duration: Long? = null,
    ): io.appwrite.models.Team<Map<String, Any>> = updateSSORequired(
        teamId,
        required,
        duration,
        nestedType = classOf(),
    )
}
