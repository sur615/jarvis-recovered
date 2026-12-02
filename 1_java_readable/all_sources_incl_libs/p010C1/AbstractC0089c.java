package p010C1;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p018E1.AbstractC0190a;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p092a.AbstractC0979a;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2056q;
import p163s2.AbstractC2057r;
import p163s2.C2043d;
import p163s2.C2044e;
import p163s2.EnumC2048i;

/* renamed from: C1.c */
/* loaded from: classes.dex */
public abstract class AbstractC0089c {

    /* renamed from: a */
    public static final Set f359a = AbstractC0928h.m1908d0(new String[]{"something", "anything", "whatever", "that", "this", "it", "one", "song", "video", "music", "gana", "gane", "track", "kuch", "kuch bhi", "pata nahi", "i don't know", "idk", "um", "uh", "hmm", "huh"});

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01fe, code lost:
    
        if (r4.equals("brightness kam") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0208, code lost:
    
        if (r4.equals("lower brightness") != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0211, code lost:
    
        if (r4.equals("less brightness") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x021b, code lost:
    
        if (r4.equals("turn down brightness") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0225, code lost:
    
        if (r4.equals("brightness down") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x022e, code lost:
    
        if (r4.equals("reduce brightness") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0237, code lost:
    
        if (r4.equals("dim the screen") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0240, code lost:
    
        if (r4.equals("screen dimmer") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0249, code lost:
    
        if (r4.equals("make it dimmer") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0252, code lost:
    
        if (r4.equals("light kam") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x025b, code lost:
    
        if (r4.equals("light kam karo") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0264, code lost:
    
        if (r4.equals("dim brightness") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x026d, code lost:
    
        if (r4.equals("brightness kam karo") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0276, code lost:
    
        if (r4.equals("dimmer") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x027f, code lost:
    
        if (r4.equals("decrease brightness") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x028f, code lost:
    
        if (r4.equals("brightness max") == false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x1345, code lost:
    
        return new p010C1.C0086E(new p010C1.C0090d(100), 0.95f, "BRIGHTNESS_MAX");
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x029d, code lost:
    
        if (r4.equals("brightest") == false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02a6, code lost:
    
        if (r4.equals("brightness full") == false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02af, code lost:
    
        if (r4.equals("brightness maximum") == false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02b8, code lost:
    
        if (r4.equals("maximum brightness") == false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02c1, code lost:
    
        if (r4.equals("max brightness") != false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02ca, code lost:
    
        if (r4.equals("full brightness") == false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02da, code lost:
    
        if (r4.equals("brightness min") == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x1336, code lost:
    
        return new p010C1.C0086E(new p010C1.C0090d(0), 0.95f, "BRIGHTNESS_MIN");
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02e9, code lost:
    
        if (r4.equals("brightness lowest") == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02f2, code lost:
    
        if (r4.equals("dimmest") != false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02fb, code lost:
    
        if (r4.equals("brightness zero") == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0304, code lost:
    
        if (r4.equals("brightness minimum") == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x030d, code lost:
    
        if (r4.equals("lowest brightness") == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0316, code lost:
    
        if (r4.equals("min brightness") == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x031f, code lost:
    
        if (r4.equals("minimum brightness") == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0377, code lost:
    
        if (r4.equals("sound up") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x1329, code lost:
    
        return new p010C1.C0086E(new p010C1.C0112z(0, 1, true), 0.95f, "VOLUME_UP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0388, code lost:
    
        if (r4.equals("crank up") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0392, code lost:
    
        if (r4.equals("up the volume") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x039c, code lost:
    
        if (r4.equals("volume badha do") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03a6, code lost:
    
        if (r4.equals("make it louder") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x03b0, code lost:
    
        if (r4.equals("raise the volume") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03ba, code lost:
    
        if (r4.equals("audio up") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x03c4, code lost:
    
        if (r4.equals("volume badhao") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03ce, code lost:
    
        if (r4.equals("raise volume") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x03d8, code lost:
    
        if (r4.equals("awaz badhao") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x03e1, code lost:
    
        if (r4.equals("turn up volume") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x03ea, code lost:
    
        if (r4.equals("increase volume") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x03f3, code lost:
    
        if (r4.equals("volume increase") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x03fc, code lost:
    
        if (r4.equals("awaz badha do") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0405, code lost:
    
        if (r4.equals("pump up the volume") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x040e, code lost:
    
        if (r4.equals("more volume") != false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0418, code lost:
    
        if (r4.equals("louder") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0421, code lost:
    
        if (r4.equals("increase the volume") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x042a, code lost:
    
        if (r4.equals("turn up the volume") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0433, code lost:
    
        if (r4.equals("volume up") == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0444, code lost:
    
        if (r4.equals("reduce the volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x131c, code lost:
    
        return new p010C1.C0086E(new p010C1.C0112z(0, -1, true), 0.95f, "VOLUME_DOWN");
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0454, code lost:
    
        if (r4.equals("turn down volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x045e, code lost:
    
        if (r4.equals("audio down") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0468, code lost:
    
        if (r4.equals("make it softer") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0472, code lost:
    
        if (r4.equals("decrease volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x047c, code lost:
    
        if (r4.equals("down the volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0486, code lost:
    
        if (r4.equals("quieter") != false) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x048f, code lost:
    
        if (r4.equals("volume kam karo") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0499, code lost:
    
        if (r4.equals("volume decrease") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x04a3, code lost:
    
        if (r4.equals("sound down") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x04ad, code lost:
    
        if (r4.equals("less volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x04b7, code lost:
    
        if (r4.equals("reduce volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x04c0, code lost:
    
        if (r4.equals("softer") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x04c9, code lost:
    
        if (r4.equals("volume down") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x04d2, code lost:
    
        if (r4.equals("make it quieter") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x04db, code lost:
    
        if (r4.equals("decrease the volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x04e4, code lost:
    
        if (r4.equals("volume kam") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x04ed, code lost:
    
        if (r4.equals("awaz kam") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x04f6, code lost:
    
        if (r4.equals("lower the volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x04ff, code lost:
    
        if (r4.equals("lower volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0508, code lost:
    
        if (r4.equals("awaz kam karo") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0511, code lost:
    
        if (r4.equals("turn down the volume") == false) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0522, code lost:
    
        if (r4.equals("silence media") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x130d, code lost:
    
        return new p010C1.C0086E(new p010C1.C0112z(0), 0.95f, "VOLUME_MUTE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0530, code lost:
    
        if (r4.equals("awaz band") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0539, code lost:
    
        if (r4.equals("mute it") != false) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0542, code lost:
    
        if (r4.equals("silent mode") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x054b, code lost:
    
        if (r4.equals("go silent") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0554, code lost:
    
        if (r4.equals("mute") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x055d, code lost:
    
        if (r4.equals("sound band") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0566, code lost:
    
        if (r4.equals("volume zero") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x056f, code lost:
    
        if (r4.equals("volume band") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0578, code lost:
    
        if (r4.equals("mute volume") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0581, code lost:
    
        if (r4.equals("mute the volume") == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0591, code lost:
    
        if (r4.equals("awaz full") == false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x12ff, code lost:
    
        return new p010C1.C0086E(new p010C1.C0112z(100), 0.95f, "VOLUME_MAX");
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x059a, code lost:
    
        if (r4.equals("max volume") == false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x05a3, code lost:
    
        if (r4.equals("loudest") == false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x05ac, code lost:
    
        if (r4.equals("volume full") == false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x05b5, code lost:
    
        if (r4.equals("full volume") == false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x05be, code lost:
    
        if (r4.equals("maximum volume") != false) goto L920;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x05c8, code lost:
    
        if (r4.equals("volume max") == false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x05d8, code lost:
    
        if (r4.equals("pause video") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x12ed, code lost:
    
        return new p010C1.C0086E(p010C1.C0099m.f371a, 0.98f, "MEDIA_PAUSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x05e6, code lost:
    
        if (r4.equals("pause music") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x05ef, code lost:
    
        if (r4.equals("pause the video") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x05f8, code lost:
    
        if (r4.equals("pause the music") != false) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0601, code lost:
    
        if (r4.equals("pause") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x060a, code lost:
    
        if (r4.equals("pause playback") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0613, code lost:
    
        if (r4.equals("stop playing") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0623, code lost:
    
        if (r4.equals("continue playback") == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x12e3, code lost:
    
        return new p010C1.C0086E(p010C1.C0107u.f379a, 0.98f, "MEDIA_RESUME");
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0631, code lost:
    
        if (r4.equals("continue playing") == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x063a, code lost:
    
        if (r4.equals("resume the music") == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0643, code lost:
    
        if (r4.equals("resume music") == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x064c, code lost:
    
        if (r4.equals("resume") == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0655, code lost:
    
        if (r4.equals("resume playing") != false) goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x065e, code lost:
    
        if (r4.equals("resume playback") == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x066e, code lost:
    
        if (r4.equals("skip this") == false) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x12d9, code lost:
    
        return new p010C1.C0086E(p010C1.C0096j.f368a, 0.98f, "MEDIA_NEXT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x067c, code lost:
    
        if (r4.equals("next video") == false) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0685, code lost:
    
        if (r4.equals("next track") != false) goto L464;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x068e, code lost:
    
        if (r4.equals("next song") == false) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0697, code lost:
    
        if (r4.equals("skip") == false) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x06a0, code lost:
    
        if (r4.equals("next") == false) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x06a9, code lost:
    
        if (r4.equals("play next") == false) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x06b9, code lost:
    
        if (r4.equals("go back") == false) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x12cf, code lost:
    
        return new p010C1.C0086E(p010C1.C0102p.f374a, 0.98f, "MEDIA_PREVIOUS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x06c2, code lost:
    
        if (r4.equals("previous song") == false) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x06cb, code lost:
    
        if (r4.equals("play previous") == false) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x06d4, code lost:
    
        if (r4.equals("previous") == false) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x06dd, code lost:
    
        if (r4.equals("previous video") != false) goto L912;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x06e7, code lost:
    
        if (r4.equals("previous track") == false) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x089f, code lost:
    
        if (r20 != false) goto L596;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x08c1, code lost:
    
        if (r16 == null) goto L606;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015f, code lost:
    
        if (r4.equals("increase brightness") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x1365, code lost:
    
        return new p010C1.C0086E(new p010C1.C0090d(0, 20, true), 0.95f, "BRIGHTNESS_UP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0170, code lost:
    
        if (r4.equals("bright up") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x017a, code lost:
    
        if (r4.equals("light badha do") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0184, code lost:
    
        if (r4.equals("turn up brightness") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018d, code lost:
    
        if (r4.equals("brightness badhao") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:759:0x107e, code lost:
    
        if (p018E1.AbstractC0190a.m437b(r1) == false) goto L852;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0196, code lost:
    
        if (r4.equals("screen brighter") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x019f, code lost:
    
        if (r4.equals("more brightness") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a8, code lost:
    
        if (r4.equals("light badhao") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b1, code lost:
    
        if (r4.equals("brightness badha do") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ba, code lost:
    
        if (r4.equals("raise brightness") != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c3, code lost:
    
        if (r4.equals("brighter") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01cc, code lost:
    
        if (r4.equals("make screen brighter") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d5, code lost:
    
        if (r4.equals("make it brighter") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01de, code lost:
    
        if (r4.equals("brightness up") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ef, code lost:
    
        if (r4.equals("make screen dimmer") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x1356, code lost:
    
        return new p010C1.C0086E(new p010C1.C0090d(0, -20, true), 0.95f, "BRIGHTNESS_DOWN");
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x095a  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0a28  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0adb  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0ae8  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0b89  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0bcd  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0c36  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0ce3  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0e61  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0edd  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0f25  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0fd1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0fdb  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x1016  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x10c0  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x10cd  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x1162  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x116e  */
    /* JADX WARN: Removed duplicated region for block: B:740:0x120d  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x1062  */
    /* JADX WARN: Removed duplicated region for block: B:762:0x1086  */
    /* JADX WARN: Removed duplicated region for block: B:764:0x0fb3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0086E m254a(boolean z2, boolean z3, String str) {
        boolean m4312D0;
        boolean m4312D02;
        boolean m4312D03;
        boolean m4312D04;
        boolean m4312D05;
        CharSequence charSequence;
        String str2;
        C2044e m2040c;
        CharSequence charSequence2;
        String str3;
        CharSequence charSequence3;
        CharSequence charSequence4;
        C2044e m2040c2;
        C2044e m2040c3;
        C2044e m2040c4;
        C2044e m2040c5;
        C2044e m2040c6;
        String str4;
        CharSequence charSequence5;
        boolean m4276G0;
        boolean z4;
        String str5;
        C2044e m2040c7;
        boolean m4312D06;
        CharSequence charSequence6;
        boolean z5;
        String str6;
        C2044e m2040c8;
        boolean m4312D07;
        String str7;
        String str8;
        String obj;
        boolean m4276G02;
        boolean m4276G03;
        boolean m4276G04;
        boolean m4276G05;
        C2044e m2040c9;
        String str9;
        String str10;
        String str11;
        Pattern compile;
        boolean m4276G06;
        boolean z6;
        boolean m4276G07;
        boolean m4276G08;
        boolean m4276G09;
        boolean m4276G010;
        boolean m4276G011;
        boolean m4312D08;
        boolean m4312D09;
        boolean m4312D010;
        boolean m4276G012;
        boolean m4276G013;
        boolean m4276G014;
        boolean m4276G015;
        boolean m4276G016;
        boolean m4276G017;
        boolean m4276G018;
        boolean m4276G019;
        boolean m4276G020;
        boolean m4276G021;
        boolean m4276G022;
        boolean m4276G023;
        boolean m4276G024;
        boolean m4312D011;
        boolean m4312D012;
        boolean m4312D013;
        boolean m4276G025;
        boolean m4276G026;
        boolean m4276G027;
        boolean m4276G028;
        boolean m4276G029;
        boolean m4276G030;
        boolean m4276G031;
        boolean m4276G032;
        boolean m4276G033;
        boolean m4276G034;
        boolean m4276G035;
        boolean m4276G036;
        boolean m4312D014;
        boolean m4312D015;
        boolean m4312D016;
        boolean m4312D017;
        boolean m4276G037;
        boolean m4276G038;
        boolean m4276G039;
        boolean m4276G040;
        boolean m4276G041;
        String str12;
        String str13;
        boolean m4276G042;
        boolean m4276G043;
        String str14;
        String str15;
        Integer m255b;
        Integer m255b2;
        String m242o = AbstractC0087a.m242o("(?i)^(hey jarvis|hi jarvis|hello jarvis|ok jarvis|jarvis|service)[,\\s]*", "compile(...)", str, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
        Pattern compile2 = Pattern.compile("[.,!?:;\"'\\s]+$");
        AbstractC1547i.m3504d("compile(...)", compile2);
        String replaceAll = compile2.matcher(m242o).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        String obj2 = AbstractC2049j.m4303h1(replaceAll).toString();
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", obj2, locale, "toLowerCase(...)");
        if (AbstractC2049j.m4286Q0(m244q)) {
            return new C0086E();
        }
        if (z2) {
            if (AbstractC0087a.m224B("^(yes|yeah|yup|send|send it|confirm|do it|sure|okay|go ahead|please send|haan|haanji|kardo|theek hai|avunu|sare|chey|aamaa|sari|ho|thik ache|thik ahe|kar da|kar do).*", "compile(...)", m244q)) {
                return new C0086E(new C0091e(true), 1.0f, "CONFIRM");
            }
            if (AbstractC0087a.m224B("^(no|nope|cancel|don't|dont|never mind|stop|abort|nahi|mat karo|ruko|vaddu|oddu|vendaam|nako|thamba|naahi|mat kara).*", "compile(...)", m244q)) {
                return new C0086E(new C0091e(false), 1.0f, "CANCEL");
            }
        }
        if (z3) {
            return new C0086E(new C0092f(m244q), 0.95f, "DISAMBIGUATION");
        }
        if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn\\s+on|open|enable|switch\\s+on)\\s+(?:the\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn|switch)\\s+(?:the\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+on$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+(?:on|chalu|jalao|chalu\\s+karo|chalu\\s+kar\\s+do|on\\s+karo|on\\s+chey|on\\s+pannu|jwalao|chalu\\s+kara|jara)$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn\\s+torch\\s+on|turn\\s+(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+on)$", "compile(...)", m244q)) {
            return new C0086E(new C0093g(true), 0.98f, "FLASH_ON");
        }
        if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn\\s+off|close|disable|switch\\s+off)\\s+(?:the\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn|switch)\\s+(?:the\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+off$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+(?:off|band|bujhao|band\\s+karo|band\\s+kar\\s+do|off\\s+karo|off\\s+chey|off\\s+pannu|nibhao|band\\s+kara|buta)$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn\\s+torch\\s+off|turn\\s+(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+off)$", "compile(...)", m244q)) {
            return new C0086E(new C0093g(false), 0.98f, "FLASH_OFF");
        }
        if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:subscribe|hit\\s+subscribe|click\\s+subscribe|press\\s+subscribe|subscribe\\s+to\\s+(?:this|the)\\s+channel|subscribe\\s+(?:karo|kardo|kar\\s+do))$", "compile(...)", m244q)) {
            return new C0086E(C0110x.f382a, 0.97f, "YOUTUBE_SUBSCRIBE");
        }
        if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make\\s+it\\s+|go\\s+)?full\\s*screen(?:\\s+mode)?$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make|go)\\s+full\\s*screen$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:expand|maximi[sz]e)\\s+(?:the\\s+)?(?:video|screen|player)$", "compile(...)", m244q) || AbstractC0087a.m224B("^full\\s*screen\\s+(?:karo|kardo|kar\\s+do)$", "compile(...)", m244q)) {
            return new C0086E(C0111y.f383a, 0.97f, "YOUTUBE_FULLSCREEN");
        }
        C2044e m2040c10 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:set|make|turn|put|bring)?\\s*(?:the\\s+)?(?:screen\\s+)?brightness\\s*(?:to|at|is|=)?\\s*(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)\\s*%?$", "compile(...)", m244q, "matcher(...)"), 0, m244q);
        if (m2040c10 == null && (m2040c10 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^(?:screen\\s+)?brightness\\s+(?:ko\\s+)?(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)\\s*(?:percent|%|karo)?$", "compile(...)", m244q, "matcher(...)"), 0, m244q)) == null) {
            m2040c10 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make|set)\\s+(?:the\\s+)?(?:screen\\s+)?brightness\\s+(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)$", "compile(...)", m244q, "matcher(...)"), 0, m244q);
        }
        if (m2040c10 != null && (m255b2 = m255b((String) ((C2043d) m2040c10.m4274a()).get(1))) != null) {
            return new C0086E(new C0090d(m255b2.intValue()), 0.96f, "BRIGHTNESS_SET");
        }
        switch (m244q.hashCode()) {
            case -767316790:
                break;
            case -432171702:
                break;
            case -74456023:
                break;
            case 197322023:
                break;
            case 339374341:
                break;
            case 584345372:
                break;
            case 833178299:
                break;
            case 876499452:
                break;
            case 1071562331:
                break;
            case 1520159520:
                break;
            case 1569025171:
                break;
            case 1820355575:
                break;
            case 1821949313:
                break;
            case 1878780143:
                break;
            default:
                switch (m244q.hashCode()) {
                    case -2105078509:
                        break;
                    case -1331727278:
                        break;
                    case -718701141:
                        break;
                    case 406608617:
                        break;
                    case 517309062:
                        break;
                    case 684123085:
                        break;
                    case 960352565:
                        break;
                    case 1015548550:
                        break;
                    case 1093821843:
                        break;
                    case 1195266891:
                        break;
                    case 1342436113:
                        break;
                    case 1371089132:
                        break;
                    case 1643321656:
                        break;
                    case 1741364944:
                        break;
                    case 1982973320:
                        break;
                    case 1984187348:
                        break;
                    default:
                        switch (m244q.hashCode()) {
                            case -1455783294:
                                break;
                            case -376285043:
                                break;
                            case 285588049:
                                break;
                            case 1071422801:
                                break;
                            case 1342501118:
                                break;
                            case 1822015564:
                                break;
                            case 1982975253:
                                break;
                            default:
                                switch (m244q.hashCode()) {
                                    case -962461789:
                                        break;
                                    case 280631007:
                                        break;
                                    case 469445503:
                                        break;
                                    case 1291220799:
                                        break;
                                    case 1343081751:
                                        break;
                                    case 1666127489:
                                        break;
                                    case 1819944033:
                                        break;
                                    case 1982975491:
                                        break;
                                    default:
                                        C2044e m2040c11 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:set|make|turn|put|bring)?\\s*(?:the\\s+)?(?:media\\s+|sound\\s+)?volume\\s*(?:to|at|is|=)?\\s*(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)\\s*%?$", "compile(...)", m244q, "matcher(...)"), 0, m244q);
                                        if (m2040c11 == null && (m2040c11 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^(?:media\\s+|sound\\s+)?volume\\s+(?:ko\\s+)?(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)\\s*(?:percent|%|karo)?$", "compile(...)", m244q, "matcher(...)"), 0, m244q)) == null) {
                                            m2040c11 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make|set)\\s+(?:the\\s+)?(?:media\\s+|sound\\s+)?volume\\s+(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)$", "compile(...)", m244q, "matcher(...)"), 0, m244q);
                                        }
                                        if (m2040c11 != null && (m255b = m255b((String) ((C2043d) m2040c11.m4274a()).get(1))) != null) {
                                            return new C0086E(new C0112z(m255b.intValue()), 0.96f, "VOLUME_SET");
                                        }
                                        switch (m244q.hashCode()) {
                                            case -2128342687:
                                                break;
                                            case -1941922325:
                                                break;
                                            case -1632167353:
                                                break;
                                            case -1096923265:
                                                break;
                                            case -1074095547:
                                                break;
                                            case -975793002:
                                                break;
                                            case -781630914:
                                                break;
                                            case -765799288:
                                                break;
                                            case -483941704:
                                                break;
                                            case -315844516:
                                                break;
                                            case -242153790:
                                                break;
                                            case 216638926:
                                                break;
                                            case 586812471:
                                                break;
                                            case 975852325:
                                                break;
                                            case 1123394141:
                                                break;
                                            case 1195156578:
                                                break;
                                            case 1285996147:
                                                break;
                                            case 1368262734:
                                                break;
                                            case 1717572940:
                                                break;
                                            case 1742597964:
                                                break;
                                            default:
                                                switch (m244q.hashCode()) {
                                                    case -2139858364:
                                                        break;
                                                    case -2084677427:
                                                        break;
                                                    case -1980305127:
                                                        break;
                                                    case -1769582552:
                                                        break;
                                                    case -1616577242:
                                                        break;
                                                    case -1554123823:
                                                        break;
                                                    case -1321058709:
                                                        break;
                                                    case -1301564066:
                                                        break;
                                                    case -933392920:
                                                        break;
                                                    case -896950697:
                                                        break;
                                                    case -854222060:
                                                        break;
                                                    case -489922687:
                                                        break;
                                                    case -401105645:
                                                        break;
                                                    case -287514908:
                                                        break;
                                                    case -17050366:
                                                        break;
                                                    case 658404833:
                                                        break;
                                                    case 672184295:
                                                        break;
                                                    case 823294172:
                                                        break;
                                                    case 1395129146:
                                                        break;
                                                    case 1490710188:
                                                        break;
                                                    case 1591109941:
                                                        break;
                                                    case 1979286691:
                                                        break;
                                                    default:
                                                        switch (m244q.hashCode()) {
                                                            case -1959638512:
                                                                break;
                                                            case -1573118207:
                                                                break;
                                                            case -933466245:
                                                                break;
                                                            case -932747282:
                                                                break;
                                                            case -401178970:
                                                                break;
                                                            case 3363353:
                                                                break;
                                                            case 422189709:
                                                                break;
                                                            case 543621774:
                                                                break;
                                                            case 1413435538:
                                                                break;
                                                            case 1425445062:
                                                                break;
                                                            case 2068429733:
                                                                break;
                                                            default:
                                                                switch (m244q.hashCode()) {
                                                                    case -1554121890:
                                                                        break;
                                                                    case -1509591782:
                                                                        break;
                                                                    case -989856309:
                                                                        break;
                                                                    case -933327915:
                                                                        break;
                                                                    case 355117300:
                                                                        break;
                                                                    case 1328714070:
                                                                        break;
                                                                    case 1425583392:
                                                                        break;
                                                                    default:
                                                                        switch (m244q.hashCode()) {
                                                                            case -1796124144:
                                                                                break;
                                                                            case -249305851:
                                                                                break;
                                                                            case 106440182:
                                                                                break;
                                                                            case 558086156:
                                                                                break;
                                                                            case 566025826:
                                                                                break;
                                                                            case 1022842747:
                                                                                break;
                                                                            case 1030782417:
                                                                                break;
                                                                            default:
                                                                                switch (m244q.hashCode()) {
                                                                                    case -2010394450:
                                                                                        break;
                                                                                    case -1865959621:
                                                                                        break;
                                                                                    case -934426579:
                                                                                        break;
                                                                                    case 35796082:
                                                                                        break;
                                                                                    case 1798914435:
                                                                                        break;
                                                                                    case 2007237045:
                                                                                        break;
                                                                                    case 2094585204:
                                                                                        break;
                                                                                    default:
                                                                                        switch (m244q.hashCode()) {
                                                                                            case -1935880097:
                                                                                                break;
                                                                                            case 3377907:
                                                                                                break;
                                                                                            case 3532159:
                                                                                                break;
                                                                                            case 1159019042:
                                                                                                break;
                                                                                            case 1570852318:
                                                                                                break;
                                                                                            case 1572434190:
                                                                                                break;
                                                                                            case 2036461727:
                                                                                                break;
                                                                                            default:
                                                                                                switch (m244q.hashCode()) {
                                                                                                    case -1472828702:
                                                                                                        break;
                                                                                                    case -1471246830:
                                                                                                        break;
                                                                                                    case -1273775369:
                                                                                                        break;
                                                                                                    case -1237030301:
                                                                                                        break;
                                                                                                    case -324637538:
                                                                                                        break;
                                                                                                    case 134002975:
                                                                                                        break;
                                                                                                    default:
                                                                                                        m4312D0 = AbstractC2057r.m4312D0(m244q, "remember ", false);
                                                                                                        if (!m4312D0) {
                                                                                                            m4312D02 = AbstractC2057r.m4312D0(m244q, "remember that ", false);
                                                                                                            if (!m4312D02) {
                                                                                                                m4312D03 = AbstractC2057r.m4312D0(m244q, "forget ", false);
                                                                                                                if (!m4312D03) {
                                                                                                                    m4312D04 = AbstractC2057r.m4312D0(m244q, "forget that ", false);
                                                                                                                    if (!m4312D04) {
                                                                                                                        m4312D05 = AbstractC2057r.m4312D0(m244q, "forget my ", false);
                                                                                                                        if (!m4312D05) {
                                                                                                                            int hashCode = m244q.hashCode();
                                                                                                                            if (hashCode == -1907670649 ? m244q.equals("what do you remember") : hashCode == -1214578300 ? m244q.equals("what do you remember about me") : hashCode == -508798511 && m244q.equals("tell me what you remember")) {
                                                                                                                                return new C0086E(C0082A.f346a, 0.98f, "MEMORY_WHAT");
                                                                                                                            }
                                                                                                                            if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:when\\s+is|what\\s+is|when's|what's|tell\\s+me|do\\s+you\\s+know)\\s+(?:my\\s+)?birthday$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:mera\\s+)?(?:birthday|janamdin)\\s+(?:kab\\s+hai|kab\\s+aata\\s+hai|kab\\s+h)$", "compile(...)", m244q) || AbstractC1547i.m3501a(m244q, "when is my birthday") || AbstractC1547i.m3501a(m244q, "what is my birthday") || AbstractC1547i.m3501a(m244q, "mera birthday kab hai")) {
                                                                                                                                return new C0086E(C0103q.f375a, 0.98f, "MEMORY_RECALL_BIRTHDAY");
                                                                                                                            }
                                                                                                                            if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:what\\s+is|what's|tell\\s+me|do\\s+you\\s+know)\\s+(?:my\\s+)?favou?rite\\s+(?:song|music|gana|track)$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:mera\\s+)?favou?rite\\s+(?:gana|song)\\s+(?:kaun\\s+sa\\s+hai|kya\\s+hai)$", "compile(...)", m244q) || AbstractC1547i.m3501a(m244q, "what is my favorite song") || AbstractC1547i.m3501a(m244q, "what is my favourite song") || AbstractC1547i.m3501a(m244q, "mera favorite gana kaun sa hai")) {
                                                                                                                                return new C0086E(C0104r.f376a, 0.98f, "MEMORY_RECALL_FAVORITE_SONG");
                                                                                                                            }
                                                                                                                            if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:what\\s+is|what's|tell\\s+me|do\\s+you\\s+know)\\s+(?:my\\s+)?(?:daily\\s+)?routine$", "compile(...)", m244q) || AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:mera\\s+)?(?:daily\\s+)?routine\\s+(?:kya\\s+hai|batao)$", "compile(...)", m244q) || AbstractC1547i.m3501a(m244q, "what is my routine") || AbstractC1547i.m3501a(m244q, "what is my daily routine") || AbstractC1547i.m3501a(m244q, "mera routine kya hai")) {
                                                                                                                                return new C0086E(C0105s.f377a, 0.98f, "MEMORY_RECALL_ROUTINE");
                                                                                                                            }
                                                                                                                            EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
                                                                                                                            Pattern compile3 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?delete\\s+(?:the\\s+)?(?:last\\s+|my\\s+|that\\s+)?(?:whatsapp\\s+)?message(?:\\s+(?:on|from|in)\\s+whatsapp)?\\s*(?:from|for)\\s+everyone(?:\\s+(?:to|for|from)\\s+([a-zA-Z0-9\\s]+))?$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile3);
                                                                                                                            Matcher matcher = compile3.matcher(m244q);
                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher);
                                                                                                                            C2044e m2040c12 = AbstractC0979a.m2040c(matcher, 0, m244q);
                                                                                                                            String str16 = null;
                                                                                                                            if (m2040c12 != null) {
                                                                                                                                String str17 = (String) AbstractC0929i.m1920r0(m2040c12.m4274a(), 1);
                                                                                                                                if (str17 == null || (str15 = AbstractC2049j.m4303h1(str17).toString()) == null || AbstractC2049j.m4286Q0(str15)) {
                                                                                                                                    str15 = null;
                                                                                                                                }
                                                                                                                                return new C0086E(new C0084C(str15, true), 0.96f, "WHATSAPP_DELETE_EVERYONE");
                                                                                                                            }
                                                                                                                            Pattern compile4 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?delete\\s+(?:the\\s+)?(?:last\\s+|my\\s+|that\\s+)?(?:whatsapp\\s+)?message(?:\\s+(?:on|from|in)\\s+whatsapp)?(?:\\s+(?:to|for)\\s+([a-zA-Z0-9\\s]+))?$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile4);
                                                                                                                            Matcher matcher2 = compile4.matcher(m244q);
                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher2);
                                                                                                                            C2044e m2040c13 = AbstractC0979a.m2040c(matcher2, 0, m244q);
                                                                                                                            if (m2040c13 != null) {
                                                                                                                                String str18 = (String) AbstractC0929i.m1920r0(m2040c13.m4274a(), 1);
                                                                                                                                if (str18 == null || (str14 = AbstractC2049j.m4303h1(str18).toString()) == null || AbstractC2049j.m4286Q0(str14)) {
                                                                                                                                    str14 = null;
                                                                                                                                }
                                                                                                                                return new C0086E(new C0084C(str14, false), 0.94f, "WHATSAPP_DELETE_FOR_ME");
                                                                                                                            }
                                                                                                                            Pattern compile5 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:whatsapp\\s+video\\s+call\\s+(?:to\\s+)?|video\\s+call\\s+(?:to\\s+)?([a-zA-Z0-9\\s]+?)\\s+on\\s+whatsapp|video\\s+call\\s+(?:to\\s+)?)([a-zA-Z0-9\\s]+?)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile5);
                                                                                                                            Pattern compile6 = Pattern.compile("^([a-zA-Z0-9]+)\\s+ko\\s+(?:whatsapp\\s+)?video\\s+call\\s*(?:karo|lagao|kardo)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile6);
                                                                                                                            Matcher matcher3 = compile5.matcher(m244q);
                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher3);
                                                                                                                            C2044e m2040c14 = AbstractC0979a.m2040c(matcher3, 0, m244q);
                                                                                                                            if (m2040c14 == null) {
                                                                                                                                Matcher matcher4 = compile6.matcher(m244q);
                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher4);
                                                                                                                                m2040c14 = AbstractC0979a.m2040c(matcher4, 0, m244q);
                                                                                                                            }
                                                                                                                            if (m2040c14 != null) {
                                                                                                                                m4276G042 = AbstractC2049j.m4276G0(m244q, "video", false);
                                                                                                                                if (!m4276G042) {
                                                                                                                                    m4276G043 = AbstractC2049j.m4276G0(m244q, "whatsapp", false);
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                str2 = "ROOT";
                                                                                                                                charSequence = ".io";
                                                                                                                                String str19 = (String) AbstractC0929i.m1920r0(m2040c14.m4274a(), 2);
                                                                                                                                if (str19 != null) {
                                                                                                                                    if (!AbstractC2049j.m4286Q0(str19)) {
                                                                                                                                        str16 = str19;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                str16 = (String) ((C2043d) m2040c14.m4274a()).get(1);
                                                                                                                                String str20 = str16;
                                                                                                                                Pattern compile7 = Pattern.compile("(?i)\\s+(on\\s+whatsapp|using\\s+whatsapp|karo|lagao|kardo)$");
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile7);
                                                                                                                                AbstractC1547i.m3505e("input", str20);
                                                                                                                                String replaceAll2 = compile7.matcher(str20).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                AbstractC1547i.m3504d("replaceAll(...)", replaceAll2);
                                                                                                                                String obj3 = AbstractC2049j.m4303h1(replaceAll2).toString();
                                                                                                                                if (!AbstractC2049j.m4286Q0(obj3) && !AbstractC0930j.m1931g0("me", "him", "her", "them", "someone", "anyone").contains(obj3)) {
                                                                                                                                    return new C0086E(new C0083B(obj3, true), 0.96f, "WHATSAPP_VIDEO_CALL");
                                                                                                                                }
                                                                                                                                Pattern compile8 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:whatsapp\\s+call(?:\\s+to)?|make\\s+a\\s+whatsapp\\s+call\\s+to|call\\s+([a-zA-Z0-9\\s]+?)\\s+on\\s+whatsapp)\\s*([a-zA-Z0-9\\s]*)$", 66);
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile8);
                                                                                                                                Pattern compile9 = Pattern.compile("^([a-zA-Z0-9]+)\\s+ko\\s+whatsapp\\s+call\\s*(?:karo|lagao|kardo)$", 66);
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile9);
                                                                                                                                Matcher matcher5 = compile8.matcher(m244q);
                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher5);
                                                                                                                                m2040c = AbstractC0979a.m2040c(matcher5, 0, m244q);
                                                                                                                                if (m2040c == null) {
                                                                                                                                    Matcher matcher6 = compile9.matcher(m244q);
                                                                                                                                    AbstractC1547i.m3504d("matcher(...)", matcher6);
                                                                                                                                    m2040c = AbstractC0979a.m2040c(matcher6, 0, m244q);
                                                                                                                                }
                                                                                                                                if (m2040c != null) {
                                                                                                                                    m4276G039 = AbstractC2049j.m4276G0(m244q, "whatsapp", false);
                                                                                                                                    if (m4276G039) {
                                                                                                                                        m4276G040 = AbstractC2049j.m4276G0(m244q, "message", false);
                                                                                                                                        if (!m4276G040) {
                                                                                                                                            charSequence3 = "message";
                                                                                                                                            m4276G041 = AbstractC2049j.m4276G0(m244q, "msg", false);
                                                                                                                                            if (m4276G041) {
                                                                                                                                                charSequence2 = ".net";
                                                                                                                                            } else {
                                                                                                                                                charSequence2 = ".net";
                                                                                                                                                String str21 = (String) AbstractC0929i.m1920r0(m2040c.m4274a(), 2);
                                                                                                                                                if (str21 == null || (str12 = AbstractC2049j.m4303h1(str21).toString()) == null) {
                                                                                                                                                    str12 = GeminiConstants.RELEASE_API_KEY;
                                                                                                                                                }
                                                                                                                                                String str22 = (String) AbstractC0929i.m1920r0(m2040c.m4274a(), 1);
                                                                                                                                                if (str22 == null || (str13 = AbstractC2049j.m4303h1(str22).toString()) == null) {
                                                                                                                                                    str13 = GeminiConstants.RELEASE_API_KEY;
                                                                                                                                                }
                                                                                                                                                if (AbstractC2049j.m4286Q0(str12)) {
                                                                                                                                                    str12 = str13;
                                                                                                                                                }
                                                                                                                                                Pattern compile10 = Pattern.compile("(?i)\\s+(on\\s+whatsapp|using\\s+whatsapp|karo|lagao)$");
                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile10);
                                                                                                                                                String replaceAll3 = compile10.matcher(str12).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                AbstractC1547i.m3504d("replaceAll(...)", replaceAll3);
                                                                                                                                                String obj4 = AbstractC2049j.m4303h1(replaceAll3).toString();
                                                                                                                                                if (!AbstractC2049j.m4286Q0(obj4)) {
                                                                                                                                                    str3 = "[.,!?:;\"'\\s]+$";
                                                                                                                                                    charSequence4 = "video";
                                                                                                                                                    if (!AbstractC0930j.m1931g0("me", "him", "her", "them", "someone").contains(obj4)) {
                                                                                                                                                        return new C0086E(new C0083B(obj4, false), 0.96f, "WHATSAPP_VOICE_CALL");
                                                                                                                                                    }
                                                                                                                                                    Pattern compile11 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:send\\s+(?:a\\s+)?(?:whatsapp\\s+)?message\\s+(?:to\\s+)?|send\\s+(?:a\\s+)?whatsapp\\s+(?:to\\s+)?|message\\s+(?:to\\s+)?|whatsapp\\s+(?:to\\s+)?)\\s*([a-zA-Z0-9]+)\\s+(?:that|saying|:)?\\s*(.+)$", 66);
                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile11);
                                                                                                                                                    Pattern compile12 = Pattern.compile("^([a-zA-Z0-9]+)\\s+ko\\s+(?:whatsapp\\s+)?(?:message|msg)?\\s*(?:bhejo|karo|bhej do)\\s*(?:saying|that|:)?\\s*(.+)$", 66);
                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile12);
                                                                                                                                                    Matcher matcher7 = compile11.matcher(str);
                                                                                                                                                    AbstractC1547i.m3504d("matcher(...)", matcher7);
                                                                                                                                                    m2040c2 = AbstractC0979a.m2040c(matcher7, 0, str);
                                                                                                                                                    if (m2040c2 == null) {
                                                                                                                                                        Matcher matcher8 = compile12.matcher(str);
                                                                                                                                                        AbstractC1547i.m3504d("matcher(...)", matcher8);
                                                                                                                                                        m2040c2 = AbstractC0979a.m2040c(matcher8, 0, str);
                                                                                                                                                    }
                                                                                                                                                    if (m2040c2 != null) {
                                                                                                                                                        CharSequence charSequence7 = (CharSequence) ((C2043d) m2040c2.m4274a()).get(1);
                                                                                                                                                        Pattern compile13 = Pattern.compile("(?i)\\s+(on\\s+whatsapp|via\\s+whatsapp|using\\s+whatsapp)$");
                                                                                                                                                        AbstractC1547i.m3504d("compile(...)", compile13);
                                                                                                                                                        AbstractC1547i.m3505e("input", charSequence7);
                                                                                                                                                        String replaceAll4 = compile13.matcher(charSequence7).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                        AbstractC1547i.m3504d("replaceAll(...)", replaceAll4);
                                                                                                                                                        String obj5 = AbstractC2049j.m4303h1(replaceAll4).toString();
                                                                                                                                                        String obj6 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c2.m4274a()).get(2)).toString();
                                                                                                                                                        List m1931g0 = AbstractC0930j.m1931g0("me", "someone", "anyone", "him", "her", "that", "to", "the", "for");
                                                                                                                                                        if (!AbstractC2049j.m4286Q0(obj5) && !AbstractC2049j.m4286Q0(obj6)) {
                                                                                                                                                            String lowerCase = obj5.toLowerCase(locale);
                                                                                                                                                            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                                                                                                                                                            if (!m1931g0.contains(lowerCase)) {
                                                                                                                                                                return new C0086E(new C0085D(obj5, obj6), 0.96f, "WHATSAPP_MESSAGE");
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    Pattern compile14 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make\\s+(?:a\\s+)?(?:phone\\s+)?call\\s+to|phone\\s+call\\s+to|dial|call(?:\\s+to)?)\\s+([a-zA-Z0-9+\\s]+)$", 66);
                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile14);
                                                                                                                                                    Pattern compile15 = Pattern.compile("^([a-zA-Z0-9+\\s]+?)\\s+ko\\s+(?:phone\\s+|call\\s+)?(?:call\\s+karo|call\\s+lagao|phone\\s+karo|phone\\s+lagao)$", 66);
                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile15);
                                                                                                                                                    Matcher matcher9 = compile14.matcher(m244q);
                                                                                                                                                    AbstractC1547i.m3504d("matcher(...)", matcher9);
                                                                                                                                                    m2040c3 = AbstractC0979a.m2040c(matcher9, 0, m244q);
                                                                                                                                                    if (m2040c3 == null) {
                                                                                                                                                        Matcher matcher10 = compile15.matcher(m244q);
                                                                                                                                                        AbstractC1547i.m3504d("matcher(...)", matcher10);
                                                                                                                                                        m2040c3 = AbstractC0979a.m2040c(matcher10, 0, m244q);
                                                                                                                                                    }
                                                                                                                                                    if (m2040c3 != null) {
                                                                                                                                                        m4276G037 = AbstractC2049j.m4276G0(m244q, "whatsapp", false);
                                                                                                                                                        if (!m4276G037) {
                                                                                                                                                            m4276G038 = AbstractC2049j.m4276G0(m244q, charSequence4, false);
                                                                                                                                                            if (!m4276G038) {
                                                                                                                                                                String obj7 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c3.m4274a()).get(1)).toString();
                                                                                                                                                                Pattern compile16 = Pattern.compile("(?i)^(him|her|them|someone|anyone|later|back)$");
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile16);
                                                                                                                                                                AbstractC1547i.m3505e("input", obj7);
                                                                                                                                                                String replaceAll5 = compile16.matcher(obj7).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                AbstractC1547i.m3504d("replaceAll(...)", replaceAll5);
                                                                                                                                                                String obj8 = AbstractC2049j.m4303h1(replaceAll5).toString();
                                                                                                                                                                List m1931g02 = AbstractC0930j.m1931g0("it", "that", "this", "day", "off", "back", "later", "yesterday", "tomorrow", "jarvis");
                                                                                                                                                                if (!AbstractC2049j.m4286Q0(obj8) && obj8.length() >= 2) {
                                                                                                                                                                    String lowerCase2 = obj8.toLowerCase(locale);
                                                                                                                                                                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                                                                                                                                                                    if (!m1931g02.contains(lowerCase2)) {
                                                                                                                                                                        return new C0086E(new C0100n(obj8), 0.96f, "PHONE_CALL");
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    Pattern compile17 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:open\\s+youtube\\s+(?:and|&)?\\s*(?:play|search)\\s+)(.+)$", 66);
                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile17);
                                                                                                                                                    Matcher matcher11 = compile17.matcher(m244q);
                                                                                                                                                    AbstractC1547i.m3504d("matcher(...)", matcher11);
                                                                                                                                                    m2040c4 = AbstractC0979a.m2040c(matcher11, 0, m244q);
                                                                                                                                                    if (m2040c4 != null) {
                                                                                                                                                        String obj9 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c4.m4274a()).get(1)).toString();
                                                                                                                                                        if (!AbstractC2049j.m4286Q0(obj9)) {
                                                                                                                                                            return new C0086E(new C0101o(obj9), 0.96f, "YOUTUBE_OPEN_AND_PLAY");
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    Pattern compile18 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:on|in|from)\\s+youtube\\s+)(.+)$", 66);
                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile18);
                                                                                                                                                    Matcher matcher12 = compile18.matcher(m244q);
                                                                                                                                                    AbstractC1547i.m3504d("matcher(...)", matcher12);
                                                                                                                                                    m2040c5 = AbstractC0979a.m2040c(matcher12, 0, m244q);
                                                                                                                                                    if (m2040c5 != null) {
                                                                                                                                                        CharSequence charSequence8 = (CharSequence) ((C2043d) m2040c5.m4274a()).get(1);
                                                                                                                                                        Pattern compile19 = Pattern.compile("(?i)\\s+(song|video|gana)$");
                                                                                                                                                        AbstractC1547i.m3504d("compile(...)", compile19);
                                                                                                                                                        AbstractC1547i.m3505e("input", charSequence8);
                                                                                                                                                        String replaceAll6 = compile19.matcher(charSequence8).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                        AbstractC1547i.m3504d("replaceAll(...)", replaceAll6);
                                                                                                                                                        String obj10 = AbstractC2049j.m4303h1(replaceAll6).toString();
                                                                                                                                                        if (!AbstractC2049j.m4286Q0(obj10)) {
                                                                                                                                                            return new C0086E(new C0101o(obj10), 0.97f, "YOUTUBE_PLAY_ON");
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    Pattern compile20 = Pattern.compile("^(.+?)\\s+(?:song|gana|video|track)?\\s*(?:play\\s+karo|play\\s+kardo|chalao|laga\\s+do|chala\\s+do|bajao|baja\\s+do)$", 66);
                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile20);
                                                                                                                                                    Matcher matcher13 = compile20.matcher(m244q);
                                                                                                                                                    AbstractC1547i.m3504d("matcher(...)", matcher13);
                                                                                                                                                    m2040c6 = AbstractC0979a.m2040c(matcher13, 0, m244q);
                                                                                                                                                    if (m2040c6 != null) {
                                                                                                                                                        m4312D016 = AbstractC2057r.m4312D0(m244q, "open ", false);
                                                                                                                                                        if (!m4312D016) {
                                                                                                                                                            m4312D017 = AbstractC2057r.m4312D0(m244q, "launch ", false);
                                                                                                                                                            if (!m4312D017) {
                                                                                                                                                                charSequence5 = "whatsapp";
                                                                                                                                                                String obj11 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c6.m4274a()).get(1)).toString();
                                                                                                                                                                Pattern compile21 = Pattern.compile("(?i)^(hey jarvis|jarvis|please|in|on|at|pe|par)\\s+");
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile21);
                                                                                                                                                                AbstractC1547i.m3505e("input", obj11);
                                                                                                                                                                String replaceAll7 = compile21.matcher(obj11).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                AbstractC1547i.m3504d("replaceAll(...)", replaceAll7);
                                                                                                                                                                Pattern compile22 = Pattern.compile("(?i)^(youtube\\s+(?:pe|par|in|on)?)\\s*");
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile22);
                                                                                                                                                                String replaceAll8 = compile22.matcher(replaceAll7).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                AbstractC1547i.m3504d("replaceAll(...)", replaceAll8);
                                                                                                                                                                Pattern compile23 = Pattern.compile("(?i)\\s+(ke\\s+gane|ka\\s+gana|song|video|gana)$");
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile23);
                                                                                                                                                                String replaceAll9 = compile23.matcher(replaceAll8).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                AbstractC1547i.m3504d("replaceAll(...)", replaceAll9);
                                                                                                                                                                String obj12 = AbstractC2049j.m4303h1(replaceAll9).toString();
                                                                                                                                                                if (AbstractC2049j.m4286Q0(obj12)) {
                                                                                                                                                                    str4 = "replaceAll(...)";
                                                                                                                                                                } else {
                                                                                                                                                                    str4 = "replaceAll(...)";
                                                                                                                                                                    if (obj12.length() > 1) {
                                                                                                                                                                        List m1931g03 = AbstractC0930j.m1931g0("cricket", "match", "game", "football");
                                                                                                                                                                        String lowerCase3 = obj12.toLowerCase(locale);
                                                                                                                                                                        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                                                                                                                                                                        if (!m1931g03.contains(lowerCase3)) {
                                                                                                                                                                            return new C0086E(new C0101o(obj12), 0.96f, "YOUTUBE_PLAY_HINGLISH_SUFFIX");
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                if (!AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:my\\s+)?(?:favou?rite\\s+song|favou?rite|song)|(?:mera\\s+)?favou?rite\\s+(?:gana|song)\\s+(?:play\\s+karo|chalao|bajao|laga\\s+do))$", "compile(...)", m244q) || AbstractC1547i.m3501a(m244q, "play something i like") || AbstractC1547i.m3501a(m244q, "play my song")) {
                                                                                                                                                                    return new C0086E(new C0101o("my favorite song"), 0.98f, "YOUTUBE_PLAY_FAVORITE");
                                                                                                                                                                }
                                                                                                                                                                Pattern compile24 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play|chalao|laga\\s+do|bajao)\\s+(?:a\\s+|the\\s+)?(?:song\\s+|video\\s+)?(.+)$", 66);
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile24);
                                                                                                                                                                Matcher matcher14 = compile24.matcher(m244q);
                                                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher14);
                                                                                                                                                                C2044e m2040c15 = AbstractC0979a.m2040c(matcher14, 0, m244q);
                                                                                                                                                                m4276G0 = AbstractC2049j.m4276G0(m244q, "game", false);
                                                                                                                                                                if (!m4276G0) {
                                                                                                                                                                    m4276G029 = AbstractC2049j.m4276G0(m244q, "match", false);
                                                                                                                                                                    if (!m4276G029) {
                                                                                                                                                                        m4276G030 = AbstractC2049j.m4276G0(m244q, "store", false);
                                                                                                                                                                        if (!m4276G030) {
                                                                                                                                                                            m4276G031 = AbstractC2049j.m4276G0(m244q, "cricket", false);
                                                                                                                                                                            if (!m4276G031) {
                                                                                                                                                                                m4276G032 = AbstractC2049j.m4276G0(m244q, "football", false);
                                                                                                                                                                                if (!m4276G032) {
                                                                                                                                                                                    m4276G033 = AbstractC2049j.m4276G0(m244q, "with", false);
                                                                                                                                                                                    if (!m4276G033) {
                                                                                                                                                                                        m4276G034 = AbstractC2049j.m4276G0(m244q, "talking", false);
                                                                                                                                                                                        if (!m4276G034) {
                                                                                                                                                                                            m4276G035 = AbstractC2049j.m4276G0(m244q, "friend", false);
                                                                                                                                                                                            if (!m4276G035) {
                                                                                                                                                                                                m4276G036 = AbstractC2049j.m4276G0(m244q, "cousin", false);
                                                                                                                                                                                                if (!m4276G036) {
                                                                                                                                                                                                    m4312D014 = AbstractC2057r.m4312D0(m244q, "open ", false);
                                                                                                                                                                                                    if (!m4312D014) {
                                                                                                                                                                                                        m4312D015 = AbstractC2057r.m4312D0(m244q, "launch ", false);
                                                                                                                                                                                                        if (!m4312D015) {
                                                                                                                                                                                                            z4 = false;
                                                                                                                                                                                                            if (m2040c15 != null || z4) {
                                                                                                                                                                                                                str5 = str4;
                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                String obj13 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c15.m4274a()).get(1)).toString();
                                                                                                                                                                                                                Pattern compile25 = Pattern.compile(str3);
                                                                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile25);
                                                                                                                                                                                                                AbstractC1547i.m3505e("input", obj13);
                                                                                                                                                                                                                String replaceAll10 = compile25.matcher(obj13).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                                                                str5 = str4;
                                                                                                                                                                                                                AbstractC1547i.m3504d(str5, replaceAll10);
                                                                                                                                                                                                                Pattern compile26 = Pattern.compile("(?i)^(in|on|at)\\s+youtube\\s+");
                                                                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile26);
                                                                                                                                                                                                                String replaceAll11 = compile26.matcher(replaceAll10).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                                                                AbstractC1547i.m3504d(str5, replaceAll11);
                                                                                                                                                                                                                Pattern compile27 = Pattern.compile("(?i)\\s+(on|in|pe|par|from|or|and)\\s+youtube$");
                                                                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile27);
                                                                                                                                                                                                                String replaceAll12 = compile27.matcher(replaceAll11).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                                                                AbstractC1547i.m3504d(str5, replaceAll12);
                                                                                                                                                                                                                Pattern compile28 = Pattern.compile("(?i)\\s+(song|video|gana|track|again)$");
                                                                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile28);
                                                                                                                                                                                                                String replaceAll13 = compile28.matcher(replaceAll12).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                                                                AbstractC1547i.m3504d(str5, replaceAll13);
                                                                                                                                                                                                                Pattern compile29 = Pattern.compile(str3);
                                                                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile29);
                                                                                                                                                                                                                String replaceAll14 = compile29.matcher(replaceAll13).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                                                                AbstractC1547i.m3504d(str5, replaceAll14);
                                                                                                                                                                                                                String obj14 = AbstractC2049j.m4303h1(replaceAll14).toString();
                                                                                                                                                                                                                if (!AbstractC2049j.m4286Q0(obj14) && obj14.length() > 1 && !AbstractC1547i.m3501a(obj14, "youtube") && !AbstractC1547i.m3501a(obj14, "song") && !AbstractC1547i.m3501a(obj14, "music")) {
                                                                                                                                                                                                                    return new C0086E(new C0101o(obj14), 0.95f, "YOUTUBE_PLAY");
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            Pattern compile30 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+on\\s+youtube|search\\s+in\\s+youtube|search\\s+youtube\\s+for|youtube\\s+pe\\s+search\\s+karo)\\s+(.+)$", 66);
                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile30);
                                                                                                                                                                                                            Matcher matcher15 = compile30.matcher(m244q);
                                                                                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher15);
                                                                                                                                                                                                            m2040c7 = AbstractC0979a.m2040c(matcher15, 0, m244q);
                                                                                                                                                                                                            Pattern compile31 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+for|search)\\s+(.+?)\\s+(?:on|in)\\s+youtube$", 66);
                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile31);
                                                                                                                                                                                                            Matcher matcher16 = compile31.matcher(m244q);
                                                                                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher16);
                                                                                                                                                                                                            C2044e m2040c16 = AbstractC0979a.m2040c(matcher16, 0, m244q);
                                                                                                                                                                                                            Pattern compile32 = Pattern.compile("^(.+?)\\s+(?:youtube\\s+pe\\s+search\\s+karo|youtube\\s+search\\s+karo)$", 66);
                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile32);
                                                                                                                                                                                                            Matcher matcher17 = compile32.matcher(m244q);
                                                                                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher17);
                                                                                                                                                                                                            C2044e m2040c17 = AbstractC0979a.m2040c(matcher17, 0, m244q);
                                                                                                                                                                                                            if (m2040c7 == null) {
                                                                                                                                                                                                                m2040c7 = m2040c16 == null ? m2040c17 : m2040c16;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            if (m2040c7 != null) {
                                                                                                                                                                                                                String obj15 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c7.m4274a()).get(1)).toString();
                                                                                                                                                                                                                Pattern compile33 = Pattern.compile("(?i)\\s+(on\\s+youtube|in\\s+youtube|pe|par|search\\s+karo)$");
                                                                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile33);
                                                                                                                                                                                                                AbstractC1547i.m3505e("input", obj15);
                                                                                                                                                                                                                String replaceAll15 = compile33.matcher(obj15).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                                                                                                                AbstractC1547i.m3504d(str5, replaceAll15);
                                                                                                                                                                                                                String obj16 = AbstractC2049j.m4303h1(replaceAll15).toString();
                                                                                                                                                                                                                if (!AbstractC2049j.m4286Q0(obj16)) {
                                                                                                                                                                                                                    return new C0086E(new C0109w(obj16), 0.96f, "YOUTUBE_SEARCH");
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            String m4311C0 = AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC0087a.m242o("\\bdot\\s+(com|org|net|in|io|co|ai|edu|gov|app|dev|me)\\b", "compile(...)", AbstractC0087a.m242o("\\s+dot\\s+", "compile(...)", m244q, ".", str5), ".$1", str5), "twenty first", "21st"), "twenty-first", "21st");
                                                                                                                                                                                                            m4312D06 = AbstractC2057r.m4312D0(m4311C0, "open ", false);
                                                                                                                                                                                                            if (!m4312D06) {
                                                                                                                                                                                                                m4312D011 = AbstractC2057r.m4312D0(m4311C0, "launch ", false);
                                                                                                                                                                                                                if (!m4312D011) {
                                                                                                                                                                                                                    m4312D012 = AbstractC2057r.m4312D0(m4311C0, "go to ", false);
                                                                                                                                                                                                                    if (!m4312D012) {
                                                                                                                                                                                                                        m4312D013 = AbstractC2057r.m4312D0(m4311C0, "browse ", false);
                                                                                                                                                                                                                        if (!m4312D013) {
                                                                                                                                                                                                                            m4276G025 = AbstractC2049j.m4276G0(m4311C0, "website", false);
                                                                                                                                                                                                                            if (!m4276G025) {
                                                                                                                                                                                                                                m4276G026 = AbstractC2049j.m4276G0(m4311C0, "tab", false);
                                                                                                                                                                                                                                if (!m4276G026) {
                                                                                                                                                                                                                                    m4276G027 = AbstractC2049j.m4276G0(m4311C0, "in chrome", false);
                                                                                                                                                                                                                                    if (!m4276G027) {
                                                                                                                                                                                                                                        m4276G028 = AbstractC2049j.m4276G0(m4311C0, "in browser", false);
                                                                                                                                                                                                                                        if (!m4276G028) {
                                                                                                                                                                                                                                            charSequence6 = "youtube";
                                                                                                                                                                                                                                            z5 = false;
                                                                                                                                                                                                                                            ArrayList m436a = AbstractC0190a.m436a(m4311C0);
                                                                                                                                                                                                                                            String str23 = str5;
                                                                                                                                                                                                                                            if (z5) {
                                                                                                                                                                                                                                                int size = m436a.size();
                                                                                                                                                                                                                                                str6 = GeminiConstants.RELEASE_API_KEY;
                                                                                                                                                                                                                                                if (size > 1 && !m436a.isEmpty()) {
                                                                                                                                                                                                                                                    Iterator it = m436a.iterator();
                                                                                                                                                                                                                                                    while (it.hasNext()) {
                                                                                                                                                                                                                                                        m4276G014 = AbstractC2049j.m4276G0(m4311C0, ".com", false);
                                                                                                                                                                                                                                                        if (!m4276G014) {
                                                                                                                                                                                                                                                            m4276G015 = AbstractC2049j.m4276G0(m4311C0, ".dev", false);
                                                                                                                                                                                                                                                            if (!m4276G015) {
                                                                                                                                                                                                                                                                m4276G016 = AbstractC2049j.m4276G0(m4311C0, ".org", false);
                                                                                                                                                                                                                                                                if (!m4276G016) {
                                                                                                                                                                                                                                                                    CharSequence charSequence9 = charSequence2;
                                                                                                                                                                                                                                                                    m4276G017 = AbstractC2049j.m4276G0(m4311C0, charSequence9, false);
                                                                                                                                                                                                                                                                    if (!m4276G017) {
                                                                                                                                                                                                                                                                        Iterator it2 = it;
                                                                                                                                                                                                                                                                        m4276G018 = AbstractC2049j.m4276G0(m4311C0, ".in", false);
                                                                                                                                                                                                                                                                        if (!m4276G018) {
                                                                                                                                                                                                                                                                            CharSequence charSequence10 = charSequence;
                                                                                                                                                                                                                                                                            m4276G019 = AbstractC2049j.m4276G0(m4311C0, charSequence10, false);
                                                                                                                                                                                                                                                                            if (!m4276G019) {
                                                                                                                                                                                                                                                                                charSequence = charSequence10;
                                                                                                                                                                                                                                                                                m4276G020 = AbstractC2049j.m4276G0(m4311C0, "wersel", false);
                                                                                                                                                                                                                                                                                if (!m4276G020) {
                                                                                                                                                                                                                                                                                    m4276G021 = AbstractC2049j.m4276G0(m4311C0, "vercel", false);
                                                                                                                                                                                                                                                                                    if (!m4276G021) {
                                                                                                                                                                                                                                                                                        m4276G022 = AbstractC2049j.m4276G0(m4311C0, "github", false);
                                                                                                                                                                                                                                                                                        if (!m4276G022) {
                                                                                                                                                                                                                                                                                            m4276G023 = AbstractC2049j.m4276G0(m4311C0, "chatgpt", false);
                                                                                                                                                                                                                                                                                            if (!m4276G023) {
                                                                                                                                                                                                                                                                                                m4276G024 = AbstractC2049j.m4276G0(m4311C0, "21st", false);
                                                                                                                                                                                                                                                                                                if (!m4276G024) {
                                                                                                                                                                                                                                                                                                    it = it2;
                                                                                                                                                                                                                                                                                                    charSequence2 = charSequence9;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        return new C0086E(new C0098l(m436a), 0.98f, "OPEN_MULTIPLE_URLS");
                                                                                                                                                                                                                                                        break;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                str6 = GeminiConstants.RELEASE_API_KEY;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            CharSequence charSequence11 = charSequence2;
                                                                                                                                                                                                                                            EnumC2048i[] enumC2048iArr2 = EnumC2048i.f6873b;
                                                                                                                                                                                                                                            Pattern compile34 = Pattern.compile(".*\\b([a-zA-Z0-9-]+\\.(?:com|org|net|in|io|co|ai|edu|gov|app|dev|me)(?:/[^\\s]*)?)\\b.*", 66);
                                                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile34);
                                                                                                                                                                                                                                            Matcher matcher18 = compile34.matcher(m4311C0);
                                                                                                                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher18);
                                                                                                                                                                                                                                            m2040c8 = AbstractC0979a.m2040c(matcher18, 0, m4311C0);
                                                                                                                                                                                                                                            if (m2040c8 != null && z5) {
                                                                                                                                                                                                                                                m4276G012 = AbstractC2049j.m4276G0(m244q, charSequence3, false);
                                                                                                                                                                                                                                                if (!m4276G012) {
                                                                                                                                                                                                                                                    m4276G013 = AbstractC2049j.m4276G0(m244q, charSequence5, false);
                                                                                                                                                                                                                                                    if (!m4276G013) {
                                                                                                                                                                                                                                                        return new C0086E(new C0098l(AbstractC0979a.m2020C(AbstractC0190a.m439d(AbstractC2049j.m4303h1((String) ((C2043d) m2040c8.m4274a()).get(1)).toString()))), 0.98f, "WEB_URL");
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            m4312D07 = AbstractC2057r.m4312D0(m4311C0, "open ", false);
                                                                                                                                                                                                                                            if (!m4312D07) {
                                                                                                                                                                                                                                                m4312D08 = AbstractC2057r.m4312D0(m4311C0, "launch ", false);
                                                                                                                                                                                                                                                if (!m4312D08) {
                                                                                                                                                                                                                                                    m4312D09 = AbstractC2057r.m4312D0(m4311C0, "go to ", false);
                                                                                                                                                                                                                                                    if (!m4312D09) {
                                                                                                                                                                                                                                                        m4312D010 = AbstractC2057r.m4312D0(m4311C0, "browse ", false);
                                                                                                                                                                                                                                                        if (!m4312D010) {
                                                                                                                                                                                                                                                            str7 = str23;
                                                                                                                                                                                                                                                            str8 = str6;
                                                                                                                                                                                                                                                            Pattern compile35 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+on\\s+google|search\\s+the\\s+web\\s+for|search\\s+google\\s+for|search\\s+for|search|google)\\s+(.+?)(?:\\s+(?:on\\s+google|on\\s+the\\s+web|online|in\\s+browser))?$", 66);
                                                                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile35);
                                                                                                                                                                                                                                                            Pattern compile36 = Pattern.compile("^(.+?)\\s+(?:search\\s+karo|search\\s+kardo|google\\s+karo|google\\s+pe\\s+search\\s+karo)$", 66);
                                                                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile36);
                                                                                                                                                                                                                                                            Matcher matcher19 = compile35.matcher(m244q);
                                                                                                                                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher19);
                                                                                                                                                                                                                                                            m2040c9 = AbstractC0979a.m2040c(matcher19, 0, m244q);
                                                                                                                                                                                                                                                            if (m2040c9 == null) {
                                                                                                                                                                                                                                                                Matcher matcher20 = compile36.matcher(m244q);
                                                                                                                                                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher20);
                                                                                                                                                                                                                                                                m2040c9 = AbstractC0979a.m2040c(matcher20, 0, m244q);
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            if (m2040c9 != null) {
                                                                                                                                                                                                                                                                m4276G011 = AbstractC2049j.m4276G0(m244q, charSequence6, false);
                                                                                                                                                                                                                                                                if (!m4276G011) {
                                                                                                                                                                                                                                                                    CharSequence charSequence12 = (CharSequence) ((C2043d) m2040c9.m4274a()).get(1);
                                                                                                                                                                                                                                                                    Pattern compile37 = Pattern.compile("(?i)\\s*(on google|on the web|on the internet|online|on browser|pe search karo|search karo|please)$");
                                                                                                                                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile37);
                                                                                                                                                                                                                                                                    str11 = "input";
                                                                                                                                                                                                                                                                    AbstractC1547i.m3505e(str11, charSequence12);
                                                                                                                                                                                                                                                                    String replaceAll16 = compile37.matcher(charSequence12).replaceAll(str8);
                                                                                                                                                                                                                                                                    AbstractC1547i.m3504d(str7, replaceAll16);
                                                                                                                                                                                                                                                                    String obj17 = AbstractC2049j.m4303h1(replaceAll16).toString();
                                                                                                                                                                                                                                                                    if (AbstractC2049j.m4286Q0(obj17) || obj17.length() <= 1) {
                                                                                                                                                                                                                                                                        str9 = "toLowerCase(...)";
                                                                                                                                                                                                                                                                        str10 = str2;
                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                        List m1931g04 = AbstractC0930j.m1931g0("me", "here", "it", "this", "that");
                                                                                                                                                                                                                                                                        Locale locale2 = Locale.ROOT;
                                                                                                                                                                                                                                                                        str9 = "toLowerCase(...)";
                                                                                                                                                                                                                                                                        str10 = str2;
                                                                                                                                                                                                                                                                        if (!m1931g04.contains(AbstractC0087a.m244q(locale2, str10, obj17, locale2, str9))) {
                                                                                                                                                                                                                                                                            return new C0086E(new C0108v(obj17), 0.95f, "WEB_SEARCH");
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    compile = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:go\\s+to\\s+background|go\\s+background|go\\s+in\\s+background|go\\s+in\\s+the\\s+background|minimize|go\\s+to\\s+home\\s+screen|go\\s+home|background\\s+me\\s+jao|background\\s+mein\\s+jao|background\\s+ki\\s+vellu|background\\s+po|background\\s+ch\\s+jao|background\\s+la\\s+ja|background\\s+e\\s+jao|send\\s+to\\s+background|go\\s+to\\s+sleep|sleep\\s+jarvis|enter\\s+standby|standby\\s+mode|so\\s+jao|paduko|sleep)$", 66);
                                                                                                                                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile);
                                                                                                                                                                                                                                                                    if (compile.matcher(m244q).matches()) {
                                                                                                                                                                                                                                                                        return new C0086E(C0095i.f367a, 1.0f, "GO_TO_BACKGROUND");
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    Pattern compile38 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:open|launch)\\s+(?:the\\s+)?([a-zA-Z0-9\\s]+)$", 66);
                                                                                                                                                                                                                                                                    AbstractC1547i.m3504d("compile(...)", compile38);
                                                                                                                                                                                                                                                                    Matcher matcher21 = compile38.matcher(m244q);
                                                                                                                                                                                                                                                                    AbstractC1547i.m3504d("matcher(...)", matcher21);
                                                                                                                                                                                                                                                                    C2044e m2040c18 = AbstractC0979a.m2040c(matcher21, 0, m244q);
                                                                                                                                                                                                                                                                    if (m2040c18 != null) {
                                                                                                                                                                                                                                                                        String obj18 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c18.m4274a()).get(1)).toString();
                                                                                                                                                                                                                                                                        Pattern compile39 = Pattern.compile("(?i)\\s+(app|application|please|for me|now)$");
                                                                                                                                                                                                                                                                        AbstractC1547i.m3504d("compile(...)", compile39);
                                                                                                                                                                                                                                                                        AbstractC1547i.m3505e(str11, obj18);
                                                                                                                                                                                                                                                                        String replaceAll17 = compile39.matcher(obj18).replaceAll(str8);
                                                                                                                                                                                                                                                                        AbstractC1547i.m3504d(str7, replaceAll17);
                                                                                                                                                                                                                                                                        String obj19 = AbstractC2049j.m4303h1(replaceAll17).toString();
                                                                                                                                                                                                                                                                        List m1931g05 = AbstractC0930j.m1931g0("door", "window", "gate", "bottle", "box", "bag", "something", "anything", "background", "tab", "website", "site");
                                                                                                                                                                                                                                                                        m4276G06 = AbstractC2049j.m4276G0(obj19, ".com", false);
                                                                                                                                                                                                                                                                        if (!m4276G06) {
                                                                                                                                                                                                                                                                            m4276G07 = AbstractC2049j.m4276G0(obj19, ".dev", false);
                                                                                                                                                                                                                                                                            if (!m4276G07) {
                                                                                                                                                                                                                                                                                m4276G08 = AbstractC2049j.m4276G0(obj19, ".org", false);
                                                                                                                                                                                                                                                                                if (!m4276G08) {
                                                                                                                                                                                                                                                                                    m4276G09 = AbstractC2049j.m4276G0(obj19, charSequence11, false);
                                                                                                                                                                                                                                                                                    if (!m4276G09) {
                                                                                                                                                                                                                                                                                        m4276G010 = AbstractC2049j.m4276G0(obj19, charSequence, false);
                                                                                                                                                                                                                                                                                        if (!m4276G010 && !AbstractC0190a.m437b(obj19)) {
                                                                                                                                                                                                                                                                                            z6 = false;
                                                                                                                                                                                                                                                                                            if (!AbstractC2049j.m4286Q0(obj19)) {
                                                                                                                                                                                                                                                                                                Locale locale3 = Locale.ROOT;
                                                                                                                                                                                                                                                                                                if (!m1931g05.contains(AbstractC0087a.m244q(locale3, str10, obj19, locale3, str9)) && !z6) {
                                                                                                                                                                                                                                                                                                    return new C0086E(new C0097k(obj19), 0.95f, "OPEN_APP");
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        z6 = true;
                                                                                                                                                                                                                                                                        if (!AbstractC2049j.m4286Q0(obj19)) {
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    return new C0086E();
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            str9 = "toLowerCase(...)";
                                                                                                                                                                                                                                                            str10 = str2;
                                                                                                                                                                                                                                                            str11 = "input";
                                                                                                                                                                                                                                                            compile = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:go\\s+to\\s+background|go\\s+background|go\\s+in\\s+background|go\\s+in\\s+the\\s+background|minimize|go\\s+to\\s+home\\s+screen|go\\s+home|background\\s+me\\s+jao|background\\s+mein\\s+jao|background\\s+ki\\s+vellu|background\\s+po|background\\s+ch\\s+jao|background\\s+la\\s+ja|background\\s+e\\s+jao|send\\s+to\\s+background|go\\s+to\\s+sleep|sleep\\s+jarvis|enter\\s+standby|standby\\s+mode|so\\s+jao|paduko|sleep)$", 66);
                                                                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile);
                                                                                                                                                                                                                                                            if (compile.matcher(m244q).matches()) {
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            str7 = str23;
                                                                                                                                                                                                                                            str8 = str6;
                                                                                                                                                                                                                                            String m242o2 = AbstractC0087a.m242o("(?i)^(the\\s+)?(website|site|web)\\s+", "compile(...)", AbstractC0087a.m242o("(?i)^(open|launch|go to|browse)\\s+(the\\s+)?", "compile(...)", m4311C0, str8, str7), str8, str7);
                                                                                                                                                                                                                                            Pattern compile40 = Pattern.compile("(?i)\\s+(website|site|web|in browser|in chrome)$");
                                                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile40);
                                                                                                                                                                                                                                            String replaceAll18 = compile40.matcher(m242o2).replaceAll(str8);
                                                                                                                                                                                                                                            AbstractC1547i.m3504d(str7, replaceAll18);
                                                                                                                                                                                                                                            obj = AbstractC2049j.m4303h1(replaceAll18).toString();
                                                                                                                                                                                                                                            m4276G02 = AbstractC2049j.m4276G0(m4311C0, "website", false);
                                                                                                                                                                                                                                            if (!m4276G02) {
                                                                                                                                                                                                                                                m4276G03 = AbstractC2049j.m4276G0(m4311C0, "site", false);
                                                                                                                                                                                                                                                if (!m4276G03) {
                                                                                                                                                                                                                                                    m4276G04 = AbstractC2049j.m4276G0(m4311C0, "in browser", false);
                                                                                                                                                                                                                                                    if (!m4276G04) {
                                                                                                                                                                                                                                                        m4276G05 = AbstractC2049j.m4276G0(m4311C0, "in chrome", false);
                                                                                                                                                                                                                                                        if (!m4276G05) {
                                                                                                                                                                                                                                                            break;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (!AbstractC2049j.m4286Q0(obj)) {
                                                                                                                                                                                                                                                return new C0086E(new C0098l(AbstractC0979a.m2020C(AbstractC0190a.m439d(obj))), 0.97f, "WEB_KNOWN_ALIAS");
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            Pattern compile352 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+on\\s+google|search\\s+the\\s+web\\s+for|search\\s+google\\s+for|search\\s+for|search|google)\\s+(.+?)(?:\\s+(?:on\\s+google|on\\s+the\\s+web|online|in\\s+browser))?$", 66);
                                                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile352);
                                                                                                                                                                                                                                            Pattern compile362 = Pattern.compile("^(.+?)\\s+(?:search\\s+karo|search\\s+kardo|google\\s+karo|google\\s+pe\\s+search\\s+karo)$", 66);
                                                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile362);
                                                                                                                                                                                                                                            Matcher matcher192 = compile352.matcher(m244q);
                                                                                                                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher192);
                                                                                                                                                                                                                                            m2040c9 = AbstractC0979a.m2040c(matcher192, 0, m244q);
                                                                                                                                                                                                                                            if (m2040c9 == null) {
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (m2040c9 != null) {
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            str9 = "toLowerCase(...)";
                                                                                                                                                                                                                                            str10 = str2;
                                                                                                                                                                                                                                            str11 = "input";
                                                                                                                                                                                                                                            compile = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:go\\s+to\\s+background|go\\s+background|go\\s+in\\s+background|go\\s+in\\s+the\\s+background|minimize|go\\s+to\\s+home\\s+screen|go\\s+home|background\\s+me\\s+jao|background\\s+mein\\s+jao|background\\s+ki\\s+vellu|background\\s+po|background\\s+ch\\s+jao|background\\s+la\\s+ja|background\\s+e\\s+jao|send\\s+to\\s+background|go\\s+to\\s+sleep|sleep\\s+jarvis|enter\\s+standby|standby\\s+mode|so\\s+jao|paduko|sleep)$", 66);
                                                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile);
                                                                                                                                                                                                                                            if (compile.matcher(m244q).matches()) {
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            charSequence6 = "youtube";
                                                                                                                                                                                                            z5 = true;
                                                                                                                                                                                                            ArrayList m436a2 = AbstractC0190a.m436a(m4311C0);
                                                                                                                                                                                                            String str232 = str5;
                                                                                                                                                                                                            if (z5) {
                                                                                                                                                                                                            }
                                                                                                                                                                                                            CharSequence charSequence112 = charSequence2;
                                                                                                                                                                                                            EnumC2048i[] enumC2048iArr22 = EnumC2048i.f6873b;
                                                                                                                                                                                                            Pattern compile342 = Pattern.compile(".*\\b([a-zA-Z0-9-]+\\.(?:com|org|net|in|io|co|ai|edu|gov|app|dev|me)(?:/[^\\s]*)?)\\b.*", 66);
                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile342);
                                                                                                                                                                                                            Matcher matcher182 = compile342.matcher(m4311C0);
                                                                                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher182);
                                                                                                                                                                                                            m2040c8 = AbstractC0979a.m2040c(matcher182, 0, m4311C0);
                                                                                                                                                                                                            if (m2040c8 != null) {
                                                                                                                                                                                                                m4276G012 = AbstractC2049j.m4276G0(m244q, charSequence3, false);
                                                                                                                                                                                                                if (!m4276G012) {
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            m4312D07 = AbstractC2057r.m4312D0(m4311C0, "open ", false);
                                                                                                                                                                                                            if (!m4312D07) {
                                                                                                                                                                                                            }
                                                                                                                                                                                                            str7 = str232;
                                                                                                                                                                                                            str8 = str6;
                                                                                                                                                                                                            String m242o22 = AbstractC0087a.m242o("(?i)^(the\\s+)?(website|site|web)\\s+", "compile(...)", AbstractC0087a.m242o("(?i)^(open|launch|go to|browse)\\s+(the\\s+)?", "compile(...)", m4311C0, str8, str7), str8, str7);
                                                                                                                                                                                                            Pattern compile402 = Pattern.compile("(?i)\\s+(website|site|web|in browser|in chrome)$");
                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile402);
                                                                                                                                                                                                            String replaceAll182 = compile402.matcher(m242o22).replaceAll(str8);
                                                                                                                                                                                                            AbstractC1547i.m3504d(str7, replaceAll182);
                                                                                                                                                                                                            obj = AbstractC2049j.m4303h1(replaceAll182).toString();
                                                                                                                                                                                                            m4276G02 = AbstractC2049j.m4276G0(m4311C0, "website", false);
                                                                                                                                                                                                            if (!m4276G02) {
                                                                                                                                                                                                            }
                                                                                                                                                                                                            if (!AbstractC2049j.m4286Q0(obj)) {
                                                                                                                                                                                                            }
                                                                                                                                                                                                            Pattern compile3522 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+on\\s+google|search\\s+the\\s+web\\s+for|search\\s+google\\s+for|search\\s+for|search|google)\\s+(.+?)(?:\\s+(?:on\\s+google|on\\s+the\\s+web|online|in\\s+browser))?$", 66);
                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile3522);
                                                                                                                                                                                                            Pattern compile3622 = Pattern.compile("^(.+?)\\s+(?:search\\s+karo|search\\s+kardo|google\\s+karo|google\\s+pe\\s+search\\s+karo)$", 66);
                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile3622);
                                                                                                                                                                                                            Matcher matcher1922 = compile3522.matcher(m244q);
                                                                                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher1922);
                                                                                                                                                                                                            m2040c9 = AbstractC0979a.m2040c(matcher1922, 0, m244q);
                                                                                                                                                                                                            if (m2040c9 == null) {
                                                                                                                                                                                                            }
                                                                                                                                                                                                            if (m2040c9 != null) {
                                                                                                                                                                                                            }
                                                                                                                                                                                                            str9 = "toLowerCase(...)";
                                                                                                                                                                                                            str10 = str2;
                                                                                                                                                                                                            str11 = "input";
                                                                                                                                                                                                            compile = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:go\\s+to\\s+background|go\\s+background|go\\s+in\\s+background|go\\s+in\\s+the\\s+background|minimize|go\\s+to\\s+home\\s+screen|go\\s+home|background\\s+me\\s+jao|background\\s+mein\\s+jao|background\\s+ki\\s+vellu|background\\s+po|background\\s+ch\\s+jao|background\\s+la\\s+ja|background\\s+e\\s+jao|send\\s+to\\s+background|go\\s+to\\s+sleep|sleep\\s+jarvis|enter\\s+standby|standby\\s+mode|so\\s+jao|paduko|sleep)$", 66);
                                                                                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile);
                                                                                                                                                                                                            if (compile.matcher(m244q).matches()) {
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                z4 = true;
                                                                                                                                                                if (m2040c15 != null) {
                                                                                                                                                                }
                                                                                                                                                                str5 = str4;
                                                                                                                                                                Pattern compile302 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+on\\s+youtube|search\\s+in\\s+youtube|search\\s+youtube\\s+for|youtube\\s+pe\\s+search\\s+karo)\\s+(.+)$", 66);
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile302);
                                                                                                                                                                Matcher matcher152 = compile302.matcher(m244q);
                                                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher152);
                                                                                                                                                                m2040c7 = AbstractC0979a.m2040c(matcher152, 0, m244q);
                                                                                                                                                                Pattern compile312 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+for|search)\\s+(.+?)\\s+(?:on|in)\\s+youtube$", 66);
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile312);
                                                                                                                                                                Matcher matcher162 = compile312.matcher(m244q);
                                                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher162);
                                                                                                                                                                C2044e m2040c162 = AbstractC0979a.m2040c(matcher162, 0, m244q);
                                                                                                                                                                Pattern compile322 = Pattern.compile("^(.+?)\\s+(?:youtube\\s+pe\\s+search\\s+karo|youtube\\s+search\\s+karo)$", 66);
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile322);
                                                                                                                                                                Matcher matcher172 = compile322.matcher(m244q);
                                                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher172);
                                                                                                                                                                C2044e m2040c172 = AbstractC0979a.m2040c(matcher172, 0, m244q);
                                                                                                                                                                if (m2040c7 == null) {
                                                                                                                                                                }
                                                                                                                                                                if (m2040c7 != null) {
                                                                                                                                                                }
                                                                                                                                                                String m4311C02 = AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC0087a.m242o("\\bdot\\s+(com|org|net|in|io|co|ai|edu|gov|app|dev|me)\\b", "compile(...)", AbstractC0087a.m242o("\\s+dot\\s+", "compile(...)", m244q, ".", str5), ".$1", str5), "twenty first", "21st"), "twenty-first", "21st");
                                                                                                                                                                m4312D06 = AbstractC2057r.m4312D0(m4311C02, "open ", false);
                                                                                                                                                                if (!m4312D06) {
                                                                                                                                                                }
                                                                                                                                                                charSequence6 = "youtube";
                                                                                                                                                                z5 = true;
                                                                                                                                                                ArrayList m436a22 = AbstractC0190a.m436a(m4311C02);
                                                                                                                                                                String str2322 = str5;
                                                                                                                                                                if (z5) {
                                                                                                                                                                }
                                                                                                                                                                CharSequence charSequence1122 = charSequence2;
                                                                                                                                                                EnumC2048i[] enumC2048iArr222 = EnumC2048i.f6873b;
                                                                                                                                                                Pattern compile3422 = Pattern.compile(".*\\b([a-zA-Z0-9-]+\\.(?:com|org|net|in|io|co|ai|edu|gov|app|dev|me)(?:/[^\\s]*)?)\\b.*", 66);
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile3422);
                                                                                                                                                                Matcher matcher1822 = compile3422.matcher(m4311C02);
                                                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher1822);
                                                                                                                                                                m2040c8 = AbstractC0979a.m2040c(matcher1822, 0, m4311C02);
                                                                                                                                                                if (m2040c8 != null) {
                                                                                                                                                                }
                                                                                                                                                                m4312D07 = AbstractC2057r.m4312D0(m4311C02, "open ", false);
                                                                                                                                                                if (!m4312D07) {
                                                                                                                                                                }
                                                                                                                                                                str7 = str2322;
                                                                                                                                                                str8 = str6;
                                                                                                                                                                String m242o222 = AbstractC0087a.m242o("(?i)^(the\\s+)?(website|site|web)\\s+", "compile(...)", AbstractC0087a.m242o("(?i)^(open|launch|go to|browse)\\s+(the\\s+)?", "compile(...)", m4311C02, str8, str7), str8, str7);
                                                                                                                                                                Pattern compile4022 = Pattern.compile("(?i)\\s+(website|site|web|in browser|in chrome)$");
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile4022);
                                                                                                                                                                String replaceAll1822 = compile4022.matcher(m242o222).replaceAll(str8);
                                                                                                                                                                AbstractC1547i.m3504d(str7, replaceAll1822);
                                                                                                                                                                obj = AbstractC2049j.m4303h1(replaceAll1822).toString();
                                                                                                                                                                m4276G02 = AbstractC2049j.m4276G0(m4311C02, "website", false);
                                                                                                                                                                if (!m4276G02) {
                                                                                                                                                                }
                                                                                                                                                                if (!AbstractC2049j.m4286Q0(obj)) {
                                                                                                                                                                }
                                                                                                                                                                Pattern compile35222 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+on\\s+google|search\\s+the\\s+web\\s+for|search\\s+google\\s+for|search\\s+for|search|google)\\s+(.+?)(?:\\s+(?:on\\s+google|on\\s+the\\s+web|online|in\\s+browser))?$", 66);
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile35222);
                                                                                                                                                                Pattern compile36222 = Pattern.compile("^(.+?)\\s+(?:search\\s+karo|search\\s+kardo|google\\s+karo|google\\s+pe\\s+search\\s+karo)$", 66);
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile36222);
                                                                                                                                                                Matcher matcher19222 = compile35222.matcher(m244q);
                                                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher19222);
                                                                                                                                                                m2040c9 = AbstractC0979a.m2040c(matcher19222, 0, m244q);
                                                                                                                                                                if (m2040c9 == null) {
                                                                                                                                                                }
                                                                                                                                                                if (m2040c9 != null) {
                                                                                                                                                                }
                                                                                                                                                                str9 = "toLowerCase(...)";
                                                                                                                                                                str10 = str2;
                                                                                                                                                                str11 = "input";
                                                                                                                                                                compile = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:go\\s+to\\s+background|go\\s+background|go\\s+in\\s+background|go\\s+in\\s+the\\s+background|minimize|go\\s+to\\s+home\\s+screen|go\\s+home|background\\s+me\\s+jao|background\\s+mein\\s+jao|background\\s+ki\\s+vellu|background\\s+po|background\\s+ch\\s+jao|background\\s+la\\s+ja|background\\s+e\\s+jao|send\\s+to\\s+background|go\\s+to\\s+sleep|sleep\\s+jarvis|enter\\s+standby|standby\\s+mode|so\\s+jao|paduko|sleep)$", 66);
                                                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile);
                                                                                                                                                                if (compile.matcher(m244q).matches()) {
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    str4 = "replaceAll(...)";
                                                                                                                                                    charSequence5 = "whatsapp";
                                                                                                                                                    if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:my\\s+)?(?:favou?rite\\s+song|favou?rite|song)|(?:mera\\s+)?favou?rite\\s+(?:gana|song)\\s+(?:play\\s+karo|chalao|bajao|laga\\s+do))$", "compile(...)", m244q)) {
                                                                                                                                                    }
                                                                                                                                                    return new C0086E(new C0101o("my favorite song"), 0.98f, "YOUTUBE_PLAY_FAVORITE");
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            str3 = "[.,!?:;\"'\\s]+$";
                                                                                                                                            charSequence4 = "video";
                                                                                                                                            Pattern compile112 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:send\\s+(?:a\\s+)?(?:whatsapp\\s+)?message\\s+(?:to\\s+)?|send\\s+(?:a\\s+)?whatsapp\\s+(?:to\\s+)?|message\\s+(?:to\\s+)?|whatsapp\\s+(?:to\\s+)?)\\s*([a-zA-Z0-9]+)\\s+(?:that|saying|:)?\\s*(.+)$", 66);
                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile112);
                                                                                                                                            Pattern compile122 = Pattern.compile("^([a-zA-Z0-9]+)\\s+ko\\s+(?:whatsapp\\s+)?(?:message|msg)?\\s*(?:bhejo|karo|bhej do)\\s*(?:saying|that|:)?\\s*(.+)$", 66);
                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile122);
                                                                                                                                            Matcher matcher72 = compile112.matcher(str);
                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher72);
                                                                                                                                            m2040c2 = AbstractC0979a.m2040c(matcher72, 0, str);
                                                                                                                                            if (m2040c2 == null) {
                                                                                                                                            }
                                                                                                                                            if (m2040c2 != null) {
                                                                                                                                            }
                                                                                                                                            Pattern compile142 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make\\s+(?:a\\s+)?(?:phone\\s+)?call\\s+to|phone\\s+call\\s+to|dial|call(?:\\s+to)?)\\s+([a-zA-Z0-9+\\s]+)$", 66);
                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile142);
                                                                                                                                            Pattern compile152 = Pattern.compile("^([a-zA-Z0-9+\\s]+?)\\s+ko\\s+(?:phone\\s+|call\\s+)?(?:call\\s+karo|call\\s+lagao|phone\\s+karo|phone\\s+lagao)$", 66);
                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile152);
                                                                                                                                            Matcher matcher92 = compile142.matcher(m244q);
                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher92);
                                                                                                                                            m2040c3 = AbstractC0979a.m2040c(matcher92, 0, m244q);
                                                                                                                                            if (m2040c3 == null) {
                                                                                                                                            }
                                                                                                                                            if (m2040c3 != null) {
                                                                                                                                            }
                                                                                                                                            Pattern compile172 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:open\\s+youtube\\s+(?:and|&)?\\s*(?:play|search)\\s+)(.+)$", 66);
                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile172);
                                                                                                                                            Matcher matcher112 = compile172.matcher(m244q);
                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher112);
                                                                                                                                            m2040c4 = AbstractC0979a.m2040c(matcher112, 0, m244q);
                                                                                                                                            if (m2040c4 != null) {
                                                                                                                                            }
                                                                                                                                            Pattern compile182 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:on|in|from)\\s+youtube\\s+)(.+)$", 66);
                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile182);
                                                                                                                                            Matcher matcher122 = compile182.matcher(m244q);
                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher122);
                                                                                                                                            m2040c5 = AbstractC0979a.m2040c(matcher122, 0, m244q);
                                                                                                                                            if (m2040c5 != null) {
                                                                                                                                            }
                                                                                                                                            Pattern compile202 = Pattern.compile("^(.+?)\\s+(?:song|gana|video|track)?\\s*(?:play\\s+karo|play\\s+kardo|chalao|laga\\s+do|chala\\s+do|bajao|baja\\s+do)$", 66);
                                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile202);
                                                                                                                                            Matcher matcher132 = compile202.matcher(m244q);
                                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher132);
                                                                                                                                            m2040c6 = AbstractC0979a.m2040c(matcher132, 0, m244q);
                                                                                                                                            if (m2040c6 != null) {
                                                                                                                                            }
                                                                                                                                            str4 = "replaceAll(...)";
                                                                                                                                            charSequence5 = "whatsapp";
                                                                                                                                            if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:my\\s+)?(?:favou?rite\\s+song|favou?rite|song)|(?:mera\\s+)?favou?rite\\s+(?:gana|song)\\s+(?:play\\s+karo|chalao|bajao|laga\\s+do))$", "compile(...)", m244q)) {
                                                                                                                                            }
                                                                                                                                            return new C0086E(new C0101o("my favorite song"), 0.98f, "YOUTUBE_PLAY_FAVORITE");
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                charSequence2 = ".net";
                                                                                                                                str3 = "[.,!?:;\"'\\s]+$";
                                                                                                                                charSequence3 = "message";
                                                                                                                                charSequence4 = "video";
                                                                                                                                Pattern compile1122 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:send\\s+(?:a\\s+)?(?:whatsapp\\s+)?message\\s+(?:to\\s+)?|send\\s+(?:a\\s+)?whatsapp\\s+(?:to\\s+)?|message\\s+(?:to\\s+)?|whatsapp\\s+(?:to\\s+)?)\\s*([a-zA-Z0-9]+)\\s+(?:that|saying|:)?\\s*(.+)$", 66);
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile1122);
                                                                                                                                Pattern compile1222 = Pattern.compile("^([a-zA-Z0-9]+)\\s+ko\\s+(?:whatsapp\\s+)?(?:message|msg)?\\s*(?:bhejo|karo|bhej do)\\s*(?:saying|that|:)?\\s*(.+)$", 66);
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile1222);
                                                                                                                                Matcher matcher722 = compile1122.matcher(str);
                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher722);
                                                                                                                                m2040c2 = AbstractC0979a.m2040c(matcher722, 0, str);
                                                                                                                                if (m2040c2 == null) {
                                                                                                                                }
                                                                                                                                if (m2040c2 != null) {
                                                                                                                                }
                                                                                                                                Pattern compile1422 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make\\s+(?:a\\s+)?(?:phone\\s+)?call\\s+to|phone\\s+call\\s+to|dial|call(?:\\s+to)?)\\s+([a-zA-Z0-9+\\s]+)$", 66);
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile1422);
                                                                                                                                Pattern compile1522 = Pattern.compile("^([a-zA-Z0-9+\\s]+?)\\s+ko\\s+(?:phone\\s+|call\\s+)?(?:call\\s+karo|call\\s+lagao|phone\\s+karo|phone\\s+lagao)$", 66);
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile1522);
                                                                                                                                Matcher matcher922 = compile1422.matcher(m244q);
                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher922);
                                                                                                                                m2040c3 = AbstractC0979a.m2040c(matcher922, 0, m244q);
                                                                                                                                if (m2040c3 == null) {
                                                                                                                                }
                                                                                                                                if (m2040c3 != null) {
                                                                                                                                }
                                                                                                                                Pattern compile1722 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:open\\s+youtube\\s+(?:and|&)?\\s*(?:play|search)\\s+)(.+)$", 66);
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile1722);
                                                                                                                                Matcher matcher1122 = compile1722.matcher(m244q);
                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher1122);
                                                                                                                                m2040c4 = AbstractC0979a.m2040c(matcher1122, 0, m244q);
                                                                                                                                if (m2040c4 != null) {
                                                                                                                                }
                                                                                                                                Pattern compile1822 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:on|in|from)\\s+youtube\\s+)(.+)$", 66);
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile1822);
                                                                                                                                Matcher matcher1222 = compile1822.matcher(m244q);
                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher1222);
                                                                                                                                m2040c5 = AbstractC0979a.m2040c(matcher1222, 0, m244q);
                                                                                                                                if (m2040c5 != null) {
                                                                                                                                }
                                                                                                                                Pattern compile2022 = Pattern.compile("^(.+?)\\s+(?:song|gana|video|track)?\\s*(?:play\\s+karo|play\\s+kardo|chalao|laga\\s+do|chala\\s+do|bajao|baja\\s+do)$", 66);
                                                                                                                                AbstractC1547i.m3504d("compile(...)", compile2022);
                                                                                                                                Matcher matcher1322 = compile2022.matcher(m244q);
                                                                                                                                AbstractC1547i.m3504d("matcher(...)", matcher1322);
                                                                                                                                m2040c6 = AbstractC0979a.m2040c(matcher1322, 0, m244q);
                                                                                                                                if (m2040c6 != null) {
                                                                                                                                }
                                                                                                                                str4 = "replaceAll(...)";
                                                                                                                                charSequence5 = "whatsapp";
                                                                                                                                if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:my\\s+)?(?:favou?rite\\s+song|favou?rite|song)|(?:mera\\s+)?favou?rite\\s+(?:gana|song)\\s+(?:play\\s+karo|chalao|bajao|laga\\s+do))$", "compile(...)", m244q)) {
                                                                                                                                }
                                                                                                                                return new C0086E(new C0101o("my favorite song"), 0.98f, "YOUTUBE_PLAY_FAVORITE");
                                                                                                                            }
                                                                                                                            charSequence = ".io";
                                                                                                                            str2 = "ROOT";
                                                                                                                            Pattern compile82 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:whatsapp\\s+call(?:\\s+to)?|make\\s+a\\s+whatsapp\\s+call\\s+to|call\\s+([a-zA-Z0-9\\s]+?)\\s+on\\s+whatsapp)\\s*([a-zA-Z0-9\\s]*)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile82);
                                                                                                                            Pattern compile92 = Pattern.compile("^([a-zA-Z0-9]+)\\s+ko\\s+whatsapp\\s+call\\s*(?:karo|lagao|kardo)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile92);
                                                                                                                            Matcher matcher52 = compile82.matcher(m244q);
                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher52);
                                                                                                                            m2040c = AbstractC0979a.m2040c(matcher52, 0, m244q);
                                                                                                                            if (m2040c == null) {
                                                                                                                            }
                                                                                                                            if (m2040c != null) {
                                                                                                                            }
                                                                                                                            charSequence2 = ".net";
                                                                                                                            str3 = "[.,!?:;\"'\\s]+$";
                                                                                                                            charSequence3 = "message";
                                                                                                                            charSequence4 = "video";
                                                                                                                            Pattern compile11222 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:send\\s+(?:a\\s+)?(?:whatsapp\\s+)?message\\s+(?:to\\s+)?|send\\s+(?:a\\s+)?whatsapp\\s+(?:to\\s+)?|message\\s+(?:to\\s+)?|whatsapp\\s+(?:to\\s+)?)\\s*([a-zA-Z0-9]+)\\s+(?:that|saying|:)?\\s*(.+)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile11222);
                                                                                                                            Pattern compile12222 = Pattern.compile("^([a-zA-Z0-9]+)\\s+ko\\s+(?:whatsapp\\s+)?(?:message|msg)?\\s*(?:bhejo|karo|bhej do)\\s*(?:saying|that|:)?\\s*(.+)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile12222);
                                                                                                                            Matcher matcher7222 = compile11222.matcher(str);
                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher7222);
                                                                                                                            m2040c2 = AbstractC0979a.m2040c(matcher7222, 0, str);
                                                                                                                            if (m2040c2 == null) {
                                                                                                                            }
                                                                                                                            if (m2040c2 != null) {
                                                                                                                            }
                                                                                                                            Pattern compile14222 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make\\s+(?:a\\s+)?(?:phone\\s+)?call\\s+to|phone\\s+call\\s+to|dial|call(?:\\s+to)?)\\s+([a-zA-Z0-9+\\s]+)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile14222);
                                                                                                                            Pattern compile15222 = Pattern.compile("^([a-zA-Z0-9+\\s]+?)\\s+ko\\s+(?:phone\\s+|call\\s+)?(?:call\\s+karo|call\\s+lagao|phone\\s+karo|phone\\s+lagao)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile15222);
                                                                                                                            Matcher matcher9222 = compile14222.matcher(m244q);
                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher9222);
                                                                                                                            m2040c3 = AbstractC0979a.m2040c(matcher9222, 0, m244q);
                                                                                                                            if (m2040c3 == null) {
                                                                                                                            }
                                                                                                                            if (m2040c3 != null) {
                                                                                                                            }
                                                                                                                            Pattern compile17222 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:open\\s+youtube\\s+(?:and|&)?\\s*(?:play|search)\\s+)(.+)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile17222);
                                                                                                                            Matcher matcher11222 = compile17222.matcher(m244q);
                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher11222);
                                                                                                                            m2040c4 = AbstractC0979a.m2040c(matcher11222, 0, m244q);
                                                                                                                            if (m2040c4 != null) {
                                                                                                                            }
                                                                                                                            Pattern compile18222 = Pattern.compile("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:on|in|from)\\s+youtube\\s+)(.+)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile18222);
                                                                                                                            Matcher matcher12222 = compile18222.matcher(m244q);
                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher12222);
                                                                                                                            m2040c5 = AbstractC0979a.m2040c(matcher12222, 0, m244q);
                                                                                                                            if (m2040c5 != null) {
                                                                                                                            }
                                                                                                                            Pattern compile20222 = Pattern.compile("^(.+?)\\s+(?:song|gana|video|track)?\\s*(?:play\\s+karo|play\\s+kardo|chalao|laga\\s+do|chala\\s+do|bajao|baja\\s+do)$", 66);
                                                                                                                            AbstractC1547i.m3504d("compile(...)", compile20222);
                                                                                                                            Matcher matcher13222 = compile20222.matcher(m244q);
                                                                                                                            AbstractC1547i.m3504d("matcher(...)", matcher13222);
                                                                                                                            m2040c6 = AbstractC0979a.m2040c(matcher13222, 0, m244q);
                                                                                                                            if (m2040c6 != null) {
                                                                                                                            }
                                                                                                                            str4 = "replaceAll(...)";
                                                                                                                            charSequence5 = "whatsapp";
                                                                                                                            if (AbstractC0087a.m224B("^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:my\\s+)?(?:favou?rite\\s+song|favou?rite|song)|(?:mera\\s+)?favou?rite\\s+(?:gana|song)\\s+(?:play\\s+karo|chalao|bajao|laga\\s+do))$", "compile(...)", m244q)) {
                                                                                                                            }
                                                                                                                            return new C0086E(new C0101o("my favorite song"), 0.98f, "YOUTUBE_PLAY_FAVORITE");
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                Pattern compile41 = Pattern.compile("(?i)^(hey jarvis|jarvis|please)?\\s*(forget that|forget my|forget about|forget)\\s*");
                                                                                                                AbstractC1547i.m3504d("compile(...)", compile41);
                                                                                                                String replaceAll19 = compile41.matcher(str).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                                AbstractC1547i.m3504d("replaceAll(...)", replaceAll19);
                                                                                                                return new C0086E(new C0094h(AbstractC2049j.m4303h1(replaceAll19).toString()), 0.95f, "MEMORY_FORGET");
                                                                                                            }
                                                                                                        }
                                                                                                        Pattern compile42 = Pattern.compile("(?i)^(hey jarvis|jarvis|please)?\\s*(remember that|remember)\\s*");
                                                                                                        AbstractC1547i.m3504d("compile(...)", compile42);
                                                                                                        String replaceAll20 = compile42.matcher(str).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                                                                                        AbstractC1547i.m3504d("replaceAll(...)", replaceAll20);
                                                                                                        return new C0086E(new C0106t(AbstractC2049j.m4303h1(replaceAll20).toString()), 0.95f, "MEMORY_REMEMBER");
                                                                                                }
                                                                                        }
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r3.equals("hundred") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return 100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if (r3.equals("minimum") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        if (r3.equals("highest") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (r3.equals("maximum") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0081, code lost:
    
        if (r3.equals("quarter") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return 25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00af, code lost:
    
        if (r3.equals("fifty") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return 50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b9, code lost:
    
        if (r3.equals("zero") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        if (r3.equals("mute") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cd, code lost:
    
        if (r3.equals("half") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00df, code lost:
    
        if (r3.equals("full") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fb, code lost:
    
        if (r3.equals("off") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0105, code lost:
    
        if (r3.equals("nil") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010f, code lost:
    
        if (r3.equals("min") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0119, code lost:
    
        if (r3.equals("max") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0129, code lost:
    
        if (r3.equals("twenty five") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0169, code lost:
    
        if (r3.equals("lowest") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003d, code lost:
    
        if (r3.equals("silence") == false) goto L98;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Integer m255b(String str) {
        Locale locale = Locale.ROOT;
        AbstractC1547i.m3504d("ROOT", locale);
        String lowerCase = str.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        String obj = AbstractC2049j.m4303h1(lowerCase).toString();
        Integer m4308x0 = AbstractC2056q.m4308x0(obj);
        if (m4308x0 != null) {
            return Integer.valueOf(AbstractC0979a.m2050m(m4308x0.intValue(), 0, 100));
        }
        switch (obj.hashCode()) {
            case -1303281206:
                if (obj.equals("eighty")) {
                    return 80;
                }
                return null;
            case -1218237760:
                if (obj.equals("seventy five")) {
                    return 75;
                }
                return null;
            case -1096862286:
                break;
            case -1045413193:
                if (obj.equals("ninety")) {
                    return 90;
                }
                return null;
            case -874698270:
                if (obj.equals("thirty")) {
                    return 30;
                }
                return null;
            case -860968463:
                if (obj.equals("twenty")) {
                    return 20;
                }
                return null;
            case -263861375:
                break;
            case 107876:
                break;
            case 108114:
                break;
            case 109073:
                break;
            case 109935:
                break;
            case 114717:
                if (obj.equals("ten")) {
                    return 10;
                }
                return null;
            case 3154575:
                break;
            case 3194931:
                break;
            case 3363353:
                break;
            case 3735208:
                break;
            case 97428936:
                break;
            case 97619214:
                if (obj.equals("forty")) {
                    return 40;
                }
                return null;
            case 109452007:
                if (obj.equals("sixty")) {
                    return 60;
                }
                return null;
            case 651403948:
                break;
            case 844740128:
                break;
            case 915484836:
                break;
            case 1064538126:
                break;
            case 1265392174:
                break;
            case 1987346258:
                if (obj.equals("seventy")) {
                    return 70;
                }
                return null;
            case 2092627105:
                break;
            default:
                return null;
        }
    }
}
