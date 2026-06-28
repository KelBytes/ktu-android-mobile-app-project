// BookResponse.java

// YApi QuickType插件生成，具体参考文档:https://plugins.jetbrains.com/plugin/18847-yapi-quicktype/documentation

package com.kelbytes.bookwise;
import java.util.List;

public class BookResponse {
    private List<GenreRows> data;
    private boolean success;

    public List<GenreRows> getData() { return data; }
    public void setData(List<GenreRows> value) { this.data = value; }

    public boolean getSuccess() { return success; }
    public void setSuccess(boolean value) { this.success = value; }
}
