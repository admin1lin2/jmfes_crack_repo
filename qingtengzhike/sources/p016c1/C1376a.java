package p016c1;

import android.support.v4.media.session.PlaybackStateCompat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/* renamed from: c1.a */
/* loaded from: classes.dex */
public class C1376a {

    /* renamed from: a */
    private static final long[] f6110a = {19416, 19168, 42352, 21717, 53856, 55632, 91476, 22176, 39632, 21970, 19168, 42422, 42192, 53840, 119381, 46400, 54944, 44450, 38320, 84343, 18800, 42160, 46261, 27216, 27968, 109396, 11104, 38256, 21234, 18800, 25958, 54432, 59984, 28309, 23248, 11104, 100067, 37600, 116951, 51536, 54432, 120998, 46416, 22176, 107956, 9680, 37584, 53938, 43344, 46423, 27808, 46416, 86869, 19872, 42416, 83315, 21168, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 103846, 38320, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 21952, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 86390, 21168, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 118966, 53840, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 111189, 27936, 44448, 84835, 37744, 18936, 18800, 25776, 92326, 59984, 27424, 108228, 43744, 41696, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 84821, 19296, 42352, 21732, 53600, 59752, 54560, 55968, 92838, 22224, 19168, 43476, 41680, 53584, 62034, 54560};

    /* renamed from: b */
    private static final String[] f6111b = {"", "正", "二", "三", "四", "五", "六", "七", "八", "九", "十", "冬", "腊"};

    /* renamed from: c */
    private static final String[] f6112c = {"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};

    /* renamed from: d */
    private static final String[] f6113d = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};

    /* renamed from: e */
    private static final String[] f6114e = {"鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊", "猴", "鸡", "狗", "猪"};

    /* renamed from: f */
    private static SimpleDateFormat f6115f = new SimpleDateFormat("yyyy年M月d日 EEEEE");

    /* renamed from: a */
    public static final String m7560a(int i6) {
        StringBuilder sb;
        String str;
        if (i6 == 10) {
            return "初十";
        }
        if (i6 == 20) {
            return "二十";
        }
        if (i6 == 30) {
            return "三十";
        }
        int i7 = i6 / 10;
        String str2 = i7 == 0 ? "初" : "";
        if (i7 == 1) {
            str2 = "十";
        }
        if (i7 == 2) {
            str2 = "廿";
        }
        if (i7 == 3) {
            str2 = "三";
        }
        switch (i6 % 10) {
            case 1:
                sb = new StringBuilder();
                sb.append(str2);
                str = "一";
                sb.append(str);
                return sb.toString();
            case 2:
                sb = new StringBuilder();
                sb.append(str2);
                str = "二";
                sb.append(str);
                return sb.toString();
            case 3:
                sb = new StringBuilder();
                sb.append(str2);
                sb.append("三");
                return sb.toString();
            case 4:
                sb = new StringBuilder();
                sb.append(str2);
                str = "四";
                sb.append(str);
                return sb.toString();
            case 5:
                sb = new StringBuilder();
                sb.append(str2);
                str = "五";
                sb.append(str);
                return sb.toString();
            case 6:
                sb = new StringBuilder();
                sb.append(str2);
                str = "六";
                sb.append(str);
                return sb.toString();
            case 7:
                sb = new StringBuilder();
                sb.append(str2);
                str = "七";
                sb.append(str);
                return sb.toString();
            case 8:
                sb = new StringBuilder();
                sb.append(str2);
                str = "八";
                sb.append(str);
                return sb.toString();
            case 9:
                sb = new StringBuilder();
                sb.append(str2);
                str = "九";
                sb.append(str);
                return sb.toString();
            default:
                return str2;
        }
    }

    /* renamed from: b */
    public static ArrayList<String> m7561b(int i6) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i7 = 1; i7 <= i6; i7++) {
            arrayList.add(m7560a(i7));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static String m7562c(int i6) {
        StringBuilder sb = new StringBuilder();
        int i7 = i6 - 4;
        sb.append(f6112c[i7 % 10]);
        sb.append(f6113d[i7 % 12]);
        sb.append("年");
        return sb.toString();
    }

    /* renamed from: d */
    public static ArrayList<String> m7563d(int i6) {
        String[] strArr;
        ArrayList<String> arrayList = new ArrayList<>();
        int i7 = 1;
        while (true) {
            strArr = f6111b;
            if (i7 >= strArr.length) {
                break;
            }
            arrayList.add(strArr[i7] + "月");
            i7++;
        }
        if (m7566g(i6) != 0) {
            arrayList.add(m7566g(i6), "闰" + strArr[m7566g(i6)] + "月");
        }
        return arrayList;
    }

    /* renamed from: e */
    public static ArrayList<String> m7564e(int i6, int i7) {
        ArrayList<String> arrayList = new ArrayList<>();
        while (i6 < i7) {
            arrayList.add(String.format("%s(%d)", m7562c(i6), Integer.valueOf(i6)));
            i6++;
        }
        return arrayList;
    }

    /* renamed from: f */
    public static final int m7565f(int i6) {
        if (m7566g(i6) != 0) {
            return (f6110a[i6 + (-1900)] & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) != 0 ? 30 : 29;
        }
        return 0;
    }

    /* renamed from: g */
    public static final int m7566g(int i6) {
        return (int) (f6110a[i6 - 1900] & 15);
    }

    /* renamed from: h */
    public static final int m7567h(int i6, int i7) {
        return (((long) (65536 >> i7)) & f6110a[i6 + (-1900)]) == 0 ? 29 : 30;
    }
}
