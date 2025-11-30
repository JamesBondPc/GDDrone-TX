package com.apextoyscn.gddrone.gallery;

public class GalleryInfo
{
    private String path;
    private boolean select;

    public GalleryInfo()
    {
        super();
    }

    public GalleryInfo(String path, boolean select)
    {
        super();
        this.path = path;
        this.select = select;
    }


    public String getPath()
    {
        return path;
    }


    public void setPath(String path)
    {
        this.path = path;
    }


    public boolean isSelect()
    {
        return select;
    }

    public void setSelect()
    {
        this.select = !select;
    }

    public void setSelect(boolean select)
    {
        this.select = select;
    }


}
