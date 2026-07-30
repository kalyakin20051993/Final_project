package utils;

public class ScenarioContext {

    private TestUser user;
    private TestAd ad;
    private String updatedAdTitle;

    public TestUser getUser() {
        return user;
    }

    public void setUser(TestUser user) {
        this.user = user;
    }

    public TestAd getAd() {
        return ad;
    }

    public void setAd(TestAd ad) {
        this.ad = ad;
    }

    public String getUpdatedAdTitle() {
        return updatedAdTitle;
    }

    public void setUpdatedAdTitle(String updatedAdTitle) {
        this.updatedAdTitle = updatedAdTitle;
    }
}
