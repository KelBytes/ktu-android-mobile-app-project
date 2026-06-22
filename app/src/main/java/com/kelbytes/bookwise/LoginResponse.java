// YApi QuickType插件生成，具体参考文档:https://plugins.jetbrains.com/plugin/18847-yapi-quicktype/documentation

package com.kelbytes.bookwise;
import java.util.List;

import java.time.OffsetDateTime;

public class LoginResponse {
    private boolean success;
    private String message;
    private String accessToken;
    private String expiresAt;

    public boolean getSuccess() { return success; }
    public void setSuccess(boolean value) { this.success = value; }

    public String getMessage() { return message; }
    public void setMessage(String value) { this.message = value; }

    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String value) { this.accessToken = value; }

    public String getExpiresAt() { return expiresAt; }
    public void setExpiresAt(String value) { this.expiresAt = value; }
}
