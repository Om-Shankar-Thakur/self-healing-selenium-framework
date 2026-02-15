package healing;

public class LocatorMetadata {

    private String locatorType;
    private String locatorValue;
    private String pageUrl;

    public LocatorMetadata(String locatorType, String locatorValue, String pageUrl) {
        this.locatorType = locatorType;
        this.locatorValue = locatorValue;
        this.pageUrl = pageUrl;
    }

    public String getLocatorType() {
        return locatorType;
    }

    public String getLocatorValue() {
        return locatorValue;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    @Override
    public String toString() {
        return locatorType + ":" + locatorValue + " | URL: " + pageUrl;
    }
}
