package p165y3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* renamed from: y3.a */
/* loaded from: classes.dex */
public class C3489a {

    /* renamed from: a */
    protected static final char[] f14530a = "0123456789ABCDEF".toCharArray();

    /* renamed from: b */
    public static int f14531b = -2;

    /* renamed from: c */
    public static int f14532c = -1;

    /* renamed from: d */
    public static int f14533d = 0;

    /* renamed from: e */
    static int f14534e = 350;

    /* renamed from: f */
    static boolean f14535f = false;

    /* renamed from: g */
    static int f14536g = 0;

    /* renamed from: h */
    static int f14537h = 0;

    /* renamed from: a */
    public static boolean m17282a(Context context, byte[] bArr) {
        Element element;
        Element element2;
        if (context == null) {
            return false;
        }
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    String m17285d = m17285d(new String(bArr));
                    Element documentElement = m17284c(new String(bArr)).getDocumentElement();
                    if (!m17286e(m17285d, "30819D300D06092A864886F70D010101050003818B0030818702818100B65392DE9F8FB338818C038E1C67BB1559D6AA72346C96E0F32576ED915D1B0B633C91660C52CE9F84D5EFAA8AE358B6F44DCDB1E160E23B3F64998FD7137F77C88F8E83FB82E84073469D8F406B4FD58F34717E44DE0AC7B5B8E394C56A5E6FD36C07429018FD799CC4FAB7EBB40157FA47DBFB4EC7D0A06B78A32F0F453D4B020111", ((Element) documentElement.getElementsByTagName("signature").item(0)).getAttribute("value"))) {
                        Log.d("ContentValues", "---checkValidate signature error: ");
                        return false;
                    }
                    NodeList elementsByTagName = documentElement.getElementsByTagName("bundleId");
                    if (elementsByTagName == null) {
                        Log.d("ContentValues", "--checkValidate bundleId is null");
                        return false;
                    }
                    Element element3 = (Element) elementsByTagName.item(0);
                    if (element3 == null || element3.getFirstChild() == null) {
                        Log.d("ContentValues", "--checkValidate bundleId is null");
                        return false;
                    }
                    String nodeValue = element3.getFirstChild().getNodeValue();
                    Log.d("ContentValues", "--checkValidate bundleId" + nodeValue + ",package:");
                    if (!context.getPackageName().equals(nodeValue)) {
                        return false;
                    }
                    NodeList elementsByTagName2 = documentElement.getElementsByTagName("authId");
                    String str = null;
                    String nodeValue2 = (elementsByTagName2 == null || (element2 = (Element) elementsByTagName2.item(0)) == null || element2.getFirstChild() == null) ? null : element2.getFirstChild().getNodeValue();
                    NodeList elementsByTagName3 = documentElement.getElementsByTagName("secret");
                    if (elementsByTagName3 != null && (element = (Element) elementsByTagName3.item(0)) != null && element.getFirstChild() != null) {
                        str = element.getFirstChild().getNodeValue();
                    }
                    if (!TextUtils.isEmpty(nodeValue2) && !TextUtils.isEmpty(str)) {
                        String nodeValue3 = ((Element) documentElement.getElementsByTagName("expiredDate").item(0)).getFirstChild().getNodeValue();
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(new SimpleDateFormat("yyyyMMdd", Locale.CHINESE).parse(nodeValue3));
                        calendar.add(5, 1);
                        if (calendar.after(Calendar.getInstance())) {
                            return true;
                        }
                        Log.d("ContentValues", "checkValidate out of date");
                        return true;
                    }
                    Log.d("ContentValues", "checkValidate autId is null");
                    return false;
                }
            } catch (Exception e6) {
                e6.printStackTrace();
                return false;
            }
        }
        Log.d("ContentValues", "---checkValidate license is null");
        return false;
    }

    /* renamed from: b */
    public static final byte[] m17283b(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = i6 * 2;
            bArr[i6] = (byte) Integer.parseInt(str.substring(i7, i7 + 2), 16);
        }
        return bArr;
    }

    /* renamed from: c */
    public static Document m17284c(String str) {
        try {
            return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(str)));
        } catch (Exception e6) {
            e6.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static String m17285d(String str) {
        String str2;
        int indexOf = str.indexOf("<signature");
        String substring = str.substring(indexOf, str.indexOf("/>", indexOf) + 2);
        try {
            str2 = new String("\r\n    ".getBytes(), "utf-8") + substring;
        } catch (UnsupportedEncodingException e6) {
            e = e6;
            str2 = "";
        }
        try {
            if (str.indexOf(str2) == -1) {
                str2 = new String("\n    ".getBytes(), "utf-8") + substring;
            }
        } catch (UnsupportedEncodingException e7) {
            e = e7;
            e.printStackTrace();
            return str.replace(str2, "");
        }
        return str.replace(str2, "");
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: e */
    public static boolean m17286e(String str, String str2, String str3) {
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(m17283b(str2)));
            Signature signature = Signature.getInstance("SHA1WithRSA");
            signature.initVerify(rSAPublicKey);
            signature.update(str.getBytes());
            return signature.verify(m17283b(str3.toLowerCase()));
        } catch (Exception e6) {
            e6.printStackTrace();
            return false;
        }
    }
}
