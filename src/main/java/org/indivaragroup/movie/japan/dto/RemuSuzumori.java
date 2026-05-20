package org.indivaragroup.movie.japan.dto;

import java.util.Date;

public class RemuSuzumori {
    String releaseCode;
    Date releaseDate;

    public RemuSuzumori(String releaseCode, Date releaseDate) {
        this.releaseCode = releaseCode;
        this.releaseDate = releaseDate;
    }

    public void setReleaseCode(String releaseCode) {
        this.releaseCode = releaseCode;
    }
    public String getReleaseCode() {
        return releaseCode;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }
}
