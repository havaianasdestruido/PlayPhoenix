package com.google.android.music.utils;

/* loaded from: classes2.dex */
public class MusicTagUtils {
    private static final String[] GENRE_DESCRIPTION;
    private static final int GENRE_DESCRIPTION_LENGTH;

    static {
        String[] strArr = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "Britpop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "JPop", "Synthpop"};
        GENRE_DESCRIPTION = strArr;
        GENRE_DESCRIPTION_LENGTH = strArr.length;
    }

    public static String getGenreName(String genreTagValue) {
        int i;
        if (genreTagValue == null) {
            return null;
        }
        int length = genreTagValue.length();
        if (length > 0 && genreTagValue.charAt(0) == '(') {
            StringBuilder sb = new StringBuilder();
            int i2 = 1;
            while (i2 < length - 1) {
                char charAt = genreTagValue.charAt(i2);
                if (!Character.isDigit(charAt)) {
                    break;
                }
                sb.append(charAt);
                i2++;
            }
            if (genreTagValue.charAt(i2) == ')') {
                try {
                    short parseShort = Short.parseShort(sb.toString());
                    if (parseShort >= 0) {
                        if (parseShort < GENRE_DESCRIPTION_LENGTH) {
                            return GENRE_DESCRIPTION[parseShort];
                        }
                        if (parseShort < 255 && (i = i2 + 1) < length) {
                            return genreTagValue.substring(i);
                        }
                    }
                } catch (NumberFormatException e) {
                }
            }
        }
        return genreTagValue;
    }
}
