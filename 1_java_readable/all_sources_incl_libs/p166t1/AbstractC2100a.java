package p166t1;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* renamed from: t1.a */
/* loaded from: classes.dex */
public abstract class AbstractC2100a {

    /* renamed from: a */
    public static final TimeZone f6997a = TimeZone.getTimeZone("UTC");

    /* renamed from: a */
    public static boolean m4399a(String str, int i, char c3) {
        return i < str.length() && str.charAt(i) == c3;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0205  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date m4400b(String str, ParsePosition parsePosition) {
        String message;
        int i;
        int i3;
        int i4;
        int i5;
        int length;
        char charAt;
        int length2;
        try {
            int index = parsePosition.getIndex();
            int i6 = index + 4;
            int m4401c = m4401c(str, index, i6);
            if (m4399a(str, i6, '-')) {
                i6 = index + 5;
            }
            int i7 = i6 + 2;
            int m4401c2 = m4401c(str, i6, i7);
            if (m4399a(str, i7, '-')) {
                i7 = i6 + 3;
            }
            int i8 = i7 + 2;
            int m4401c3 = m4401c(str, i7, i8);
            boolean m4399a = m4399a(str, i8, 'T');
            if (!m4399a && str.length() <= i8) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(m4401c, m4401c2 - 1, m4401c3);
                gregorianCalendar.setLenient(false);
                parsePosition.setIndex(i8);
                return gregorianCalendar.getTime();
            }
            if (m4399a) {
                int i9 = i7 + 5;
                int m4401c4 = m4401c(str, i7 + 3, i9);
                if (m4399a(str, i9, ':')) {
                    i9 = i7 + 6;
                }
                int i10 = i9 + 2;
                int m4401c5 = m4401c(str, i9, i10);
                if (m4399a(str, i10, ':')) {
                    i10 = i9 + 3;
                }
                if (str.length() <= i10 || (charAt = str.charAt(i10)) == 'Z' || charAt == '+' || charAt == '-') {
                    i3 = m4401c5;
                    i4 = 0;
                    i5 = 0;
                    i8 = i10;
                    i = m4401c4;
                } else {
                    int i11 = i10 + 2;
                    i5 = m4401c(str, i10, i11);
                    if (i5 > 59 && i5 < 63) {
                        i5 = 59;
                    }
                    if (m4399a(str, i11, '.')) {
                        int i12 = i10 + 3;
                        for (int i13 = i10 + 4; i13 < str.length(); i13++) {
                            char charAt2 = str.charAt(i13);
                            if (charAt2 >= '0' && charAt2 <= '9') {
                            }
                            length2 = i13;
                        }
                        length2 = str.length();
                        int min = Math.min(length2, i10 + 6);
                        i4 = m4401c(str, i12, min);
                        int i14 = min - i12;
                        if (i14 == 1) {
                            i4 *= 100;
                        } else if (i14 == 2) {
                            i4 *= 10;
                        }
                        i = m4401c4;
                        i8 = length2;
                        i3 = m4401c5;
                    } else {
                        i = m4401c4;
                        i8 = i11;
                        i3 = m4401c5;
                        i4 = 0;
                    }
                }
            } else {
                i = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
            }
            if (str.length() <= i8) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char charAt3 = str.charAt(i8);
            TimeZone timeZone = f6997a;
            if (charAt3 == 'Z') {
                length = i8 + 1;
            } else {
                if (charAt3 != '+' && charAt3 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + charAt3 + "'");
                }
                String substring = str.substring(i8);
                if (substring.length() < 5) {
                    substring = substring + "00";
                }
                length = i8 + substring.length();
                if (!"+0000".equals(substring) && !"+00:00".equals(substring)) {
                    String str2 = "GMT" + substring;
                    timeZone = TimeZone.getTimeZone(str2);
                    String id = timeZone.getID();
                    if (!id.equals(str2) && !id.replace(":", GeminiConstants.RELEASE_API_KEY).equals(str2)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone.getID());
                    }
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, m4401c);
            gregorianCalendar2.set(2, m4401c2 - 1);
            gregorianCalendar2.set(5, m4401c3);
            gregorianCalendar2.set(11, i);
            gregorianCalendar2.set(12, i3);
            gregorianCalendar2.set(13, i5);
            gregorianCalendar2.set(14, i4);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (IllegalArgumentException e) {
            e = e;
            String str3 = str == null ? null : "\"" + str + '\"';
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str3 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (IndexOutOfBoundsException e3) {
            e = e3;
            if (str == null) {
            }
            message = e.getMessage();
            if (message != null) {
            }
            message = "(" + e.getClass().getName() + ")";
            ParseException parseException2 = new ParseException("Failed to parse date [" + str3 + "]: " + message, parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (NumberFormatException e4) {
            e = e4;
            if (str == null) {
            }
            message = e.getMessage();
            if (message != null) {
            }
            message = "(" + e.getClass().getName() + ")";
            ParseException parseException22 = new ParseException("Failed to parse date [" + str3 + "]: " + message, parsePosition.getIndex());
            parseException22.initCause(e);
            throw parseException22;
        }
    }

    /* renamed from: c */
    public static int m4401c(String str, int i, int i3) {
        int i4;
        int i5;
        if (i < 0 || i3 > str.length() || i > i3) {
            throw new NumberFormatException(str);
        }
        if (i < i3) {
            i5 = i + 1;
            int digit = Character.digit(str.charAt(i), 10);
            if (digit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i3));
            }
            i4 = -digit;
        } else {
            i4 = 0;
            i5 = i;
        }
        while (i5 < i3) {
            int i6 = i5 + 1;
            int digit2 = Character.digit(str.charAt(i5), 10);
            if (digit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i3));
            }
            i4 = (i4 * 10) - digit2;
            i5 = i6;
        }
        return -i4;
    }
}
