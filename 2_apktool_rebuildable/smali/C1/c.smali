.class public abstract LC1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 22

    const-string v18, "um"

    const-string v19, "uh"

    const-string v0, "something"

    const-string v1, "anything"

    const-string v2, "whatever"

    const-string v3, "that"

    const-string v4, "this"

    const-string v5, "it"

    const-string v6, "one"

    const-string v7, "song"

    const-string v8, "video"

    const-string v9, "music"

    const-string v10, "gana"

    const-string v11, "gane"

    const-string v12, "track"

    const-string v13, "kuch"

    const-string v14, "kuch bhi"

    const-string v15, "pata nahi"

    const-string v16, "i don\'t know"

    const-string v17, "idk"

    const-string v20, "hmm"

    const-string v21, "huh"

    filled-new-array/range {v0 .. v21}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, LC1/c;->a:Ljava/util/Set;

    return-void
.end method

.method public static a(ZZLjava/lang/String;)LC1/E;
    .locals 34

    move-object/from16 v0, p2

    const-string v2, ".io"

    const-string v3, ".net"

    const-string v4, "(?i)^(hey jarvis|hi jarvis|hello jarvis|ok jarvis|jarvis|service)[,\\s]*"

    const-string v5, "compile(...)"

    const-string v6, ""

    const-string v7, "replaceAll(...)"

    invoke-static {v4, v5, v0, v6, v7}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v8, "[.,!?:;\"\'\\s]+$"

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v9

    invoke-static {v5, v9}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v9, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v4

    invoke-virtual {v4, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v7, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v10, "ROOT"

    const-string v11, "toLowerCase(...)"

    invoke-static {v9, v10, v4, v9, v11}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v12

    if-eqz v12, :cond_0

    new-instance v0, LC1/E;

    invoke-direct {v0}, LC1/E;-><init>()V

    return-object v0

    :cond_0
    const/high16 v12, 0x3f800000    # 1.0f

    const/4 v13, 0x0

    const/4 v14, 0x1

    if-eqz p0, :cond_2

    const-string v15, "^(yes|yeah|yup|send|send it|confirm|do it|sure|okay|go ahead|please send|haan|haanji|kardo|theek hai|avunu|sare|chey|aamaa|sari|ho|thik ache|thik ahe|kar da|kar do).*"

    invoke-static {v15, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v15

    if-eqz v15, :cond_1

    new-instance v0, LC1/E;

    new-instance v1, LC1/e;

    invoke-direct {v1, v14}, LC1/e;-><init>(Z)V

    const-string v2, "CONFIRM"

    invoke-direct {v0, v1, v12, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_1
    const-string v15, "^(no|nope|cancel|don\'t|dont|never mind|stop|abort|nahi|mat karo|ruko|vaddu|oddu|vendaam|nako|thamba|naahi|mat kara).*"

    invoke-static {v15, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v15

    if-eqz v15, :cond_2

    new-instance v0, LC1/E;

    new-instance v1, LC1/e;

    invoke-direct {v1, v13}, LC1/e;-><init>(Z)V

    const-string v2, "CANCEL"

    invoke-direct {v0, v1, v12, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_2
    const v15, 0x3f733333    # 0.95f

    if-eqz p1, :cond_3

    new-instance v0, LC1/E;

    new-instance v1, LC1/f;

    invoke-direct {v1, v4}, LC1/f;-><init>(Ljava/lang/String;)V

    const-string v2, "DISAMBIGUATION"

    invoke-direct {v0, v1, v15, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_3
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn\\s+on|open|enable|switch\\s+on)\\s+(?:the\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn|switch)\\s+(?:the\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+on$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+(?:on|chalu|jalao|chalu\\s+karo|chalu\\s+kar\\s+do|on\\s+karo|on\\s+chey|on\\s+pannu|jwalao|chalu\\s+kara|jara)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn\\s+torch\\s+on|turn\\s+(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+on)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    :cond_4
    const v3, 0x3f7ae148    # 0.98f

    goto/16 :goto_47

    :cond_5
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn\\s+off|close|disable|switch\\s+off)\\s+(?:the\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_70

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn|switch)\\s+(?:the\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+off$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_70

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+(?:off|band|bujhao|band\\s+karo|band\\s+kar\\s+do|off\\s+karo|off\\s+chey|off\\s+pannu|nibhao|band\\s+kara|buta)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_70

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:turn\\s+torch\\s+off|turn\\s+(?:flash\\s*light|flash\\s*lite|flashlight|flash|torch|light|batti)\\s+off)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_6

    goto/16 :goto_46

    :cond_6
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:subscribe|hit\\s+subscribe|click\\s+subscribe|press\\s+subscribe|subscribe\\s+to\\s+(?:this|the)\\s+channel|subscribe\\s+(?:karo|kardo|kar\\s+do))$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    const v12, 0x3f7851ec    # 0.97f

    if-eqz v1, :cond_7

    new-instance v0, LC1/E;

    sget-object v1, LC1/x;->a:LC1/x;

    const-string v2, "YOUTUBE_SUBSCRIBE"

    invoke-direct {v0, v1, v12, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_7
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make\\s+it\\s+|go\\s+)?full\\s*screen(?:\\s+mode)?$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6f

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make|go)\\s+full\\s*screen$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6f

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:expand|maximi[sz]e)\\s+(?:the\\s+)?(?:video|screen|player)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6f

    const-string v1, "^full\\s*screen\\s+(?:karo|kardo|kar\\s+do)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8

    goto/16 :goto_45

    :cond_8
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:set|make|turn|put|bring)?\\s*(?:the\\s+)?(?:screen\\s+)?brightness\\s*(?:to|at|is|=)?\\s*(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)\\s*%?$"

    const-string v15, "matcher(...)"

    invoke-static {v1, v5, v4, v15}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    if-nez v1, :cond_9

    const-string v1, "^(?:screen\\s+)?brightness\\s+(?:ko\\s+)?(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)\\s*(?:percent|%|karo)?$"

    invoke-static {v1, v5, v4, v15}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    if-nez v1, :cond_9

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make|set)\\s+(?:the\\s+)?(?:screen\\s+)?brightness\\s+(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)$"

    invoke-static {v1, v5, v4, v15}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    :cond_9
    const v12, 0x3f75c28f    # 0.96f

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ls2/d;

    invoke-virtual {v1, v14}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, LC1/c;->b(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_a

    new-instance v0, LC1/E;

    new-instance v2, LC1/d;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-direct {v2, v1}, LC1/d;-><init>(I)V

    const-string v1, "BRIGHTNESS_SET"

    invoke-direct {v0, v2, v12, v1}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_a
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v1, "increase brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_1

    :cond_b
    :goto_0
    move v4, v13

    move v5, v14

    const v3, 0x3f733333    # 0.95f

    goto/16 :goto_44

    :sswitch_1
    const-string v1, "bright up"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_1

    :sswitch_2
    const-string v1, "light badha do"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_1

    :sswitch_3
    const-string v1, "turn up brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_1

    :sswitch_4
    const-string v1, "brightness badhao"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_1

    :sswitch_5
    const-string v1, "screen brighter"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_1

    :sswitch_6
    const-string v1, "more brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_1

    :sswitch_7
    const-string v1, "light badhao"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_1

    :sswitch_8
    const-string v1, "brightness badha do"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_1

    :sswitch_9
    const-string v1, "raise brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    goto :goto_0

    :sswitch_a
    const-string v1, "brighter"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_1

    :sswitch_b
    const-string v1, "make screen brighter"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_1

    :sswitch_c
    const-string v1, "make it brighter"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_1

    :sswitch_d
    const-string v1, "brightness up"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    :cond_c
    :goto_1
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_1

    goto/16 :goto_3

    :sswitch_e
    const-string v1, "make screen dimmer"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_3

    :cond_d
    :goto_2
    const v3, 0x3f733333    # 0.95f

    goto/16 :goto_43

    :sswitch_f
    const-string v1, "brightness kam"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_3

    :sswitch_10
    const-string v1, "lower brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_e

    goto :goto_2

    :sswitch_11
    const-string v1, "less brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_3

    :sswitch_12
    const-string v1, "turn down brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_3

    :sswitch_13
    const-string v1, "brightness down"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_14
    const-string v1, "reduce brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_15
    const-string v1, "dim the screen"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_16
    const-string v1, "screen dimmer"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_17
    const-string v1, "make it dimmer"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_18
    const-string v1, "light kam"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_19
    const-string v1, "light kam karo"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_1a
    const-string v1, "dim brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_1b
    const-string v1, "brightness kam karo"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_1c
    const-string v1, "dimmer"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_3

    :sswitch_1d
    const-string v1, "decrease brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    :cond_e
    :goto_3
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_2

    goto :goto_5

    :sswitch_1e
    const-string v1, "brightness max"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto :goto_5

    :cond_f
    :goto_4
    const v3, 0x3f733333    # 0.95f

    goto/16 :goto_42

    :sswitch_1f
    const-string v1, "brightest"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto :goto_5

    :sswitch_20
    const-string v1, "brightness full"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto :goto_5

    :sswitch_21
    const-string v1, "brightness maximum"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto :goto_5

    :sswitch_22
    const-string v1, "maximum brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto :goto_5

    :sswitch_23
    const-string v1, "max brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_10

    goto :goto_4

    :sswitch_24
    const-string v1, "full brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    :cond_10
    :goto_5
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_3

    goto :goto_7

    :sswitch_25
    const-string v1, "brightness min"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_7

    :cond_11
    :goto_6
    move v2, v13

    const v3, 0x3f733333    # 0.95f

    goto/16 :goto_41

    :sswitch_26
    const-string v1, "brightness lowest"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_7

    :sswitch_27
    const-string v1, "dimmest"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12

    goto :goto_6

    :sswitch_28
    const-string v1, "brightness zero"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_7

    :sswitch_29
    const-string v1, "brightness minimum"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_7

    :sswitch_2a
    const-string v1, "lowest brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_7

    :sswitch_2b
    const-string v1, "min brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_7

    :sswitch_2c
    const-string v1, "minimum brightness"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    :cond_12
    :goto_7
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:set|make|turn|put|bring)?\\s*(?:the\\s+)?(?:media\\s+|sound\\s+)?volume\\s*(?:to|at|is|=)?\\s*(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)\\s*%?$"

    invoke-static {v1, v5, v4, v15}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    if-nez v1, :cond_13

    const-string v1, "^(?:media\\s+|sound\\s+)?volume\\s+(?:ko\\s+)?(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)\\s*(?:percent|%|karo)?$"

    invoke-static {v1, v5, v4, v15}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    if-nez v1, :cond_13

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make|set)\\s+(?:the\\s+)?(?:media\\s+|sound\\s+)?volume\\s+(\\d{1,3}|zero|mute|min|minimum|lowest|silence|nil|off|ten|twenty|twenty five|quarter|thirty|forty|fifty|half|sixty|seventy|seventy five|eighty|ninety|hundred|full|max|maximum|highest)$"

    invoke-static {v1, v5, v4, v15}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    :cond_13
    if-eqz v1, :cond_14

    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ls2/d;

    invoke-virtual {v1, v14}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, LC1/c;->b(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_14

    new-instance v0, LC1/E;

    new-instance v2, LC1/z;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-direct {v2, v1}, LC1/z;-><init>(I)V

    const-string v1, "VOLUME_SET"

    invoke-direct {v0, v2, v12, v1}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_14
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_4

    goto/16 :goto_9

    :sswitch_2d
    const-string v1, "sound up"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_9

    :cond_15
    :goto_8
    move v2, v13

    move v5, v14

    const v3, 0x3f733333    # 0.95f

    goto/16 :goto_40

    :sswitch_2e
    const-string v1, "crank up"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_9

    :sswitch_2f
    const-string v1, "up the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_9

    :sswitch_30
    const-string v1, "volume badha do"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_9

    :sswitch_31
    const-string v1, "make it louder"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_9

    :sswitch_32
    const-string v1, "raise the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_9

    :sswitch_33
    const-string v1, "audio up"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_9

    :sswitch_34
    const-string v1, "volume badhao"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_9

    :sswitch_35
    const-string v1, "raise volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_9

    :sswitch_36
    const-string v1, "awaz badhao"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_9

    :sswitch_37
    const-string v1, "turn up volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_9

    :sswitch_38
    const-string v1, "increase volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_9

    :sswitch_39
    const-string v1, "volume increase"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_9

    :sswitch_3a
    const-string v1, "awaz badha do"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_9

    :sswitch_3b
    const-string v1, "pump up the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_9

    :sswitch_3c
    const-string v1, "more volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    goto/16 :goto_8

    :sswitch_3d
    const-string v1, "louder"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_9

    :sswitch_3e
    const-string v1, "increase the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_9

    :sswitch_3f
    const-string v1, "turn up the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_9

    :sswitch_40
    const-string v1, "volume up"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    :cond_16
    :goto_9
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_5

    goto/16 :goto_b

    :sswitch_41
    const-string v1, "reduce the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :cond_17
    :goto_a
    move v2, v13

    const v3, 0x3f733333    # 0.95f

    goto/16 :goto_3f

    :sswitch_42
    const-string v1, "turn down volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :sswitch_43
    const-string v1, "audio down"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :sswitch_44
    const-string v1, "make it softer"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :sswitch_45
    const-string v1, "decrease volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :sswitch_46
    const-string v1, "down the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :sswitch_47
    const-string v1, "quieter"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_18

    goto :goto_a

    :sswitch_48
    const-string v1, "volume kam karo"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :sswitch_49
    const-string v1, "volume decrease"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :sswitch_4a
    const-string v1, "sound down"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :sswitch_4b
    const-string v1, "less volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_b

    :sswitch_4c
    const-string v1, "reduce volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_4d
    const-string v1, "softer"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_4e
    const-string v1, "volume down"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_4f
    const-string v1, "make it quieter"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_50
    const-string v1, "decrease the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_51
    const-string v1, "volume kam"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_52
    const-string v1, "awaz kam"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_53
    const-string v1, "lower the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_54
    const-string v1, "lower volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_55
    const-string v1, "awaz kam karo"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_b

    :sswitch_56
    const-string v1, "turn down the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    :cond_18
    :goto_b
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_6

    goto/16 :goto_d

    :sswitch_57
    const-string v1, "silence media"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_d

    :cond_19
    :goto_c
    const v3, 0x3f733333    # 0.95f

    goto/16 :goto_3e

    :sswitch_58
    const-string v1, "awaz band"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_d

    :sswitch_59
    const-string v1, "mute it"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a

    goto :goto_c

    :sswitch_5a
    const-string v1, "silent mode"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_d

    :sswitch_5b
    const-string v1, "go silent"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_d

    :sswitch_5c
    const-string v1, "mute"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_d

    :sswitch_5d
    const-string v1, "sound band"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_d

    :sswitch_5e
    const-string v1, "volume zero"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_d

    :sswitch_5f
    const-string v1, "volume band"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_d

    :sswitch_60
    const-string v1, "mute volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_d

    :sswitch_61
    const-string v1, "mute the volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    :cond_1a
    :goto_d
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_7

    goto :goto_e

    :sswitch_62
    const-string v1, "awaz full"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6e

    goto :goto_e

    :sswitch_63
    const-string v1, "max volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6e

    goto :goto_e

    :sswitch_64
    const-string v1, "loudest"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6e

    goto :goto_e

    :sswitch_65
    const-string v1, "volume full"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6e

    goto :goto_e

    :sswitch_66
    const-string v1, "full volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6e

    goto :goto_e

    :sswitch_67
    const-string v1, "maximum volume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    goto/16 :goto_3d

    :sswitch_68
    const-string v1, "volume max"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6e

    :cond_1b
    :goto_e
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_8

    goto :goto_10

    :sswitch_69
    const-string v1, "pause video"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_10

    :cond_1c
    :goto_f
    const v3, 0x3f7ae148    # 0.98f

    goto/16 :goto_3c

    :sswitch_6a
    const-string v1, "pause music"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_10

    :sswitch_6b
    const-string v1, "pause the video"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_10

    :sswitch_6c
    const-string v1, "pause the music"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1d

    goto :goto_f

    :sswitch_6d
    const-string v1, "pause"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_10

    :sswitch_6e
    const-string v1, "pause playback"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_10

    :sswitch_6f
    const-string v1, "stop playing"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    :cond_1d
    :goto_10
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_9

    goto :goto_12

    :sswitch_70
    const-string v1, "continue playback"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_12

    :cond_1e
    :goto_11
    const v3, 0x3f7ae148    # 0.98f

    goto/16 :goto_3b

    :sswitch_71
    const-string v1, "continue playing"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_12

    :sswitch_72
    const-string v1, "resume the music"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_12

    :sswitch_73
    const-string v1, "resume music"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_12

    :sswitch_74
    const-string v1, "resume"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_12

    :sswitch_75
    const-string v1, "resume playing"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f

    goto :goto_11

    :sswitch_76
    const-string v1, "resume playback"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    :cond_1f
    :goto_12
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_a

    goto :goto_14

    :sswitch_77
    const-string v1, "skip this"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto :goto_14

    :cond_20
    :goto_13
    const v3, 0x3f7ae148    # 0.98f

    goto/16 :goto_3a

    :sswitch_78
    const-string v1, "next video"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto :goto_14

    :sswitch_79
    const-string v1, "next track"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_21

    goto :goto_13

    :sswitch_7a
    const-string v1, "next song"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto :goto_14

    :sswitch_7b
    const-string v1, "skip"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto :goto_14

    :sswitch_7c
    const-string v1, "next"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto :goto_14

    :sswitch_7d
    const-string v1, "play next"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    :cond_21
    :goto_14
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_b

    goto :goto_15

    :sswitch_7e
    const-string v1, "go back"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6d

    goto :goto_15

    :sswitch_7f
    const-string v1, "previous song"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6d

    goto :goto_15

    :sswitch_80
    const-string v1, "play previous"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6d

    goto :goto_15

    :sswitch_81
    const-string v1, "previous"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6d

    goto :goto_15

    :sswitch_82
    const-string v1, "previous video"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_22

    goto/16 :goto_39

    :sswitch_83
    const-string v1, "previous track"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6d

    :cond_22
    :goto_15
    const-string v1, "remember "

    invoke-static {v4, v1}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_23

    const-string v1, "remember that "

    invoke-static {v4, v1}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_24

    :cond_23
    move-object v2, v6

    move-object v3, v7

    goto/16 :goto_38

    :cond_24
    const-string v1, "forget "

    invoke-static {v4, v1}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_25

    const-string v1, "forget that "

    invoke-static {v4, v1}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_25

    const-string v1, "forget my "

    invoke-static {v4, v1}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_26

    :cond_25
    move-object v2, v6

    move-object v3, v7

    goto/16 :goto_37

    :cond_26
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v12, -0x71b4be79

    if-eq v1, v12, :cond_2a

    const v12, -0x4864fe7c

    if-eq v1, v12, :cond_29

    const v12, -0x1e53a62f

    if-eq v1, v12, :cond_27

    goto :goto_17

    :cond_27
    const-string v1, "tell me what you remember"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_28

    goto :goto_17

    :cond_28
    :goto_16
    const v3, 0x3f7ae148    # 0.98f

    goto/16 :goto_36

    :cond_29
    const-string v1, "what do you remember about me"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2b

    goto :goto_16

    :cond_2a
    const-string v1, "what do you remember"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_28

    :cond_2b
    :goto_17
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:when\\s+is|what\\s+is|when\'s|what\'s|tell\\s+me|do\\s+you\\s+know)\\s+(?:my\\s+)?birthday$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2c

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:mera\\s+)?(?:birthday|janamdin)\\s+(?:kab\\s+hai|kab\\s+aata\\s+hai|kab\\s+h)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2c

    const-string v1, "when is my birthday"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2c

    const-string v1, "what is my birthday"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2c

    const-string v1, "mera birthday kab hai"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2d

    :cond_2c
    const v3, 0x3f7ae148    # 0.98f

    goto/16 :goto_35

    :cond_2d
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:what\\s+is|what\'s|tell\\s+me|do\\s+you\\s+know)\\s+(?:my\\s+)?favou?rite\\s+(?:song|music|gana|track)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2e

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:mera\\s+)?favou?rite\\s+(?:gana|song)\\s+(?:kaun\\s+sa\\s+hai|kya\\s+hai)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2e

    const-string v1, "what is my favorite song"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2e

    const-string v1, "what is my favourite song"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2e

    const-string v1, "mera favorite gana kaun sa hai"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2f

    :cond_2e
    const v3, 0x3f7ae148    # 0.98f

    goto/16 :goto_34

    :cond_2f
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:what\\s+is|what\'s|tell\\s+me|do\\s+you\\s+know)\\s+(?:my\\s+)?(?:daily\\s+)?routine$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_30

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:mera\\s+)?(?:daily\\s+)?routine\\s+(?:kya\\s+hai|batao)$"

    invoke-static {v1, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_30

    const-string v1, "what is my routine"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_30

    const-string v1, "what is my daily routine"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_30

    const-string v1, "mera routine kya hai"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31

    :cond_30
    const v3, 0x3f7ae148    # 0.98f

    goto/16 :goto_33

    :cond_31
    sget-object v1, Ls2/i;->b:[Ls2/i;

    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?delete\\s+(?:the\\s+)?(?:last\\s+|my\\s+|that\\s+)?(?:whatsapp\\s+)?message(?:\\s+(?:on|from|in)\\s+whatsapp)?\\s*(?:from|for)\\s+everyone(?:\\s+(?:to|for|from)\\s+([a-zA-Z0-9\\s]+))?$"

    const/16 v12, 0x42

    invoke-static {v1, v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    const/16 v16, 0x0

    if-eqz v1, :cond_33

    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v14}, LY1/i;->r0(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_32

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_32

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_32

    goto :goto_18

    :cond_32
    move-object/from16 v0, v16

    :goto_18
    new-instance v1, LC1/E;

    new-instance v2, LC1/C;

    invoke-direct {v2, v0, v14}, LC1/C;-><init>(Ljava/lang/String;Z)V

    const-string v0, "WHATSAPP_DELETE_EVERYONE"

    const v3, 0x3f75c28f    # 0.96f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_33
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?delete\\s+(?:the\\s+)?(?:last\\s+|my\\s+|that\\s+)?(?:whatsapp\\s+)?message(?:\\s+(?:on|from|in)\\s+whatsapp)?(?:\\s+(?:to|for)\\s+([a-zA-Z0-9\\s]+))?$"

    invoke-static {v1, v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    if-eqz v1, :cond_35

    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v14}, LY1/i;->r0(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_34

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_34

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_34

    goto :goto_19

    :cond_34
    move-object/from16 v0, v16

    :goto_19
    new-instance v1, LC1/E;

    new-instance v2, LC1/C;

    invoke-direct {v2, v0, v13}, LC1/C;-><init>(Ljava/lang/String;Z)V

    const v0, 0x3f70a3d7    # 0.94f

    const-string v3, "WHATSAPP_DELETE_FOR_ME"

    invoke-direct {v1, v2, v0, v3}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_35
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:whatsapp\\s+video\\s+call\\s+(?:to\\s+)?|video\\s+call\\s+(?:to\\s+)?([a-zA-Z0-9\\s]+?)\\s+on\\s+whatsapp|video\\s+call\\s+(?:to\\s+)?)([a-zA-Z0-9\\s]+?)$"

    invoke-static {v1, v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v14, "^([a-zA-Z0-9]+)\\s+ko\\s+(?:whatsapp\\s+)?video\\s+call\\s*(?:karo|lagao|kardo)$"

    invoke-static {v14, v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v14

    invoke-static {v5, v14}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    if-nez v1, :cond_36

    invoke-virtual {v14, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1, v13, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    :cond_36
    const-string v14, "video"

    const-string v13, "input"

    const-string v12, "whatsapp"

    if-eqz v1, :cond_38

    invoke-static {v4, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v20

    if-nez v20, :cond_37

    invoke-static {v4, v12}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v20

    if-eqz v20, :cond_38

    :cond_37
    move-object/from16 v20, v10

    goto :goto_1a

    :cond_38
    move-object/from16 v21, v2

    move-object/from16 v20, v10

    goto/16 :goto_1e

    :goto_1a
    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v10

    move-object/from16 v21, v2

    const/4 v2, 0x2

    invoke-static {v10, v2}, LY1/i;->r0(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    if-eqz v10, :cond_3b

    invoke-static {v10}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_39

    move-object/from16 v16, v10

    :cond_39
    if-nez v16, :cond_3a

    goto :goto_1c

    :cond_3a
    :goto_1b
    move-object/from16 v1, v16

    goto :goto_1d

    :cond_3b
    :goto_1c
    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ls2/d;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v16, v1

    check-cast v16, Ljava/lang/String;

    goto :goto_1b

    :goto_1d
    const-string v2, "(?i)\\s+(on\\s+whatsapp|using\\s+whatsapp|karo|lagao|kardo)$"

    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    invoke-static {v5, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_3c

    const-string v24, "her"

    const-string v25, "them"

    const-string v22, "me"

    const-string v23, "him"

    const-string v26, "someone"

    const-string v27, "anyone"

    filled-new-array/range {v22 .. v27}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3c

    new-instance v0, LC1/E;

    new-instance v2, LC1/B;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, LC1/B;-><init>(Ljava/lang/String;Z)V

    const-string v1, "WHATSAPP_VIDEO_CALL"

    const v3, 0x3f75c28f    # 0.96f

    invoke-direct {v0, v2, v3, v1}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_3c
    :goto_1e
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:whatsapp\\s+call(?:\\s+to)?|make\\s+a\\s+whatsapp\\s+call\\s+to|call\\s+([a-zA-Z0-9\\s]+?)\\s+on\\s+whatsapp)\\s*([a-zA-Z0-9\\s]*)$"

    const/16 v2, 0x42

    invoke-static {v1, v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "^([a-zA-Z0-9]+)\\s+ko\\s+whatsapp\\s+call\\s*(?:karo|lagao|kardo)$"

    invoke-static {v10, v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v10

    invoke-static {v5, v10}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v2, 0x0

    invoke-static {v1, v2, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    if-nez v1, :cond_3d

    invoke-virtual {v10, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1, v2, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    :cond_3d
    const-string v2, "me"

    const-string v10, "message"

    if-eqz v1, :cond_45

    invoke-static {v4, v12}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v16

    if-eqz v16, :cond_45

    invoke-static {v4, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v16

    if-nez v16, :cond_45

    move-object/from16 v16, v10

    const-string v10, "msg"

    invoke-static {v4, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_44

    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v10

    move-object/from16 v22, v3

    const/4 v3, 0x2

    invoke-static {v10, v3}, LY1/i;->r0(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    if-eqz v10, :cond_3e

    invoke-static {v10}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_3f

    :cond_3e
    move-object v3, v6

    :cond_3f
    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v1

    const/4 v10, 0x1

    invoke-static {v1, v10}, LY1/i;->r0(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_40

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_41

    :cond_40
    move-object v1, v6

    :cond_41
    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_42

    goto :goto_1f

    :cond_42
    move-object v3, v1

    :goto_1f
    const-string v1, "(?i)\\s+(on\\s+whatsapp|using\\s+whatsapp|karo|lagao)$"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_43

    const-string v3, "him"

    const-string v10, "her"

    move-object/from16 v23, v8

    const-string v8, "them"

    move-object/from16 v24, v14

    const-string v14, "someone"

    filled-new-array {v2, v3, v10, v8, v14}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_46

    new-instance v0, LC1/E;

    new-instance v2, LC1/B;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, LC1/B;-><init>(Ljava/lang/String;Z)V

    const-string v1, "WHATSAPP_VOICE_CALL"

    const v3, 0x3f75c28f    # 0.96f

    invoke-direct {v0, v2, v3, v1}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_43
    :goto_20
    move-object/from16 v23, v8

    :goto_21
    move-object/from16 v24, v14

    goto :goto_22

    :cond_44
    move-object/from16 v22, v3

    goto :goto_20

    :cond_45
    move-object/from16 v22, v3

    move-object/from16 v23, v8

    move-object/from16 v16, v10

    goto :goto_21

    :cond_46
    :goto_22
    const-string v1, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:send\\s+(?:a\\s+)?(?:whatsapp\\s+)?message\\s+(?:to\\s+)?|send\\s+(?:a\\s+)?whatsapp\\s+(?:to\\s+)?|message\\s+(?:to\\s+)?|whatsapp\\s+(?:to\\s+)?)\\s*([a-zA-Z0-9]+)\\s+(?:that|saying|:)?\\s*(.+)$"

    const/16 v3, 0x42

    invoke-static {v1, v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v8, "^([a-zA-Z0-9]+)\\s+ko\\s+(?:whatsapp\\s+)?(?:message|msg)?\\s*(?:bhejo|karo|bhej do)\\s*(?:saying|that|:)?\\s*(.+)$"

    invoke-static {v8, v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v8

    invoke-static {v5, v8}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v3, 0x0

    invoke-static {v1, v3, v0}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    if-nez v1, :cond_47

    invoke-virtual {v8, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1, v3, v0}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    :cond_47
    if-eqz v1, :cond_48

    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    const-string v3, "(?i)\\s+(on\\s+whatsapp|via\\s+whatsapp|using\\s+whatsapp)$"

    invoke-static {v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v3

    invoke-static {v5, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ls2/d;

    const/4 v3, 0x2

    invoke-virtual {v1, v3}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v30, "that"

    const-string v31, "to"

    const-string v25, "me"

    const-string v26, "someone"

    const-string v27, "anyone"

    const-string v28, "him"

    const-string v29, "her"

    const-string v32, "the"

    const-string v33, "for"

    filled-new-array/range {v25 .. v33}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_48

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_48

    invoke-virtual {v0, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v11, v8}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v3, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_48

    new-instance v2, LC1/E;

    new-instance v3, LC1/D;

    invoke-direct {v3, v0, v1}, LC1/D;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "WHATSAPP_MESSAGE"

    const v1, 0x3f75c28f    # 0.96f

    invoke-direct {v2, v3, v1, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v2

    :cond_48
    const-string v0, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:make\\s+(?:a\\s+)?(?:phone\\s+)?call\\s+to|phone\\s+call\\s+to|dial|call(?:\\s+to)?)\\s+([a-zA-Z0-9+\\s]+)$"

    const/16 v1, 0x42

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "^([a-zA-Z0-9+\\s]+?)\\s+ko\\s+(?:phone\\s+|call\\s+)?(?:call\\s+karo|call\\s+lagao|phone\\s+karo|phone\\s+lagao)$"

    invoke-static {v3, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v3

    invoke-static {v5, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v0, v1, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-nez v0, :cond_49

    invoke-virtual {v3, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0, v1, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    :cond_49
    if-eqz v0, :cond_4a

    invoke-static {v4, v12}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4a

    move-object/from16 v1, v24

    invoke-static {v4, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4a

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "(?i)^(him|her|them|someone|anyone|later|back)$"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v30, "later"

    const-string v31, "yesterday"

    const-string v24, "it"

    const-string v25, "that"

    const-string v26, "this"

    const-string v27, "day"

    const-string v28, "off"

    const-string v29, "back"

    const-string v32, "tomorrow"

    const-string v33, "jarvis"

    filled-new-array/range {v24 .. v33}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_4a

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v8, 0x2

    if-lt v3, v8, :cond_4a

    invoke-virtual {v0, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v11, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4a

    new-instance v1, LC1/E;

    new-instance v2, LC1/n;

    invoke-direct {v2, v0}, LC1/n;-><init>(Ljava/lang/String;)V

    const-string v0, "PHONE_CALL"

    const v3, 0x3f75c28f    # 0.96f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_4a
    const-string v0, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:open\\s+youtube\\s+(?:and|&)?\\s*(?:play|search)\\s+)(.+)$"

    const/16 v1, 0x42

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v0, v1, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_4b

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4b

    new-instance v1, LC1/E;

    new-instance v2, LC1/o;

    invoke-direct {v2, v0}, LC1/o;-><init>(Ljava/lang/String;)V

    const-string v0, "YOUTUBE_OPEN_AND_PLAY"

    const v3, 0x3f75c28f    # 0.96f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_4b
    const-string v0, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:on|in|from)\\s+youtube\\s+)(.+)$"

    const/16 v1, 0x42

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v0, v1, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_4c

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    const-string v1, "(?i)\\s+(song|video|gana)$"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4c

    new-instance v1, LC1/E;

    new-instance v2, LC1/o;

    invoke-direct {v2, v0}, LC1/o;-><init>(Ljava/lang/String;)V

    const-string v0, "YOUTUBE_PLAY_ON"

    const v3, 0x3f7851ec    # 0.97f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_4c
    const-string v0, "^(.+?)\\s+(?:song|gana|video|track)?\\s*(?:play\\s+karo|play\\s+kardo|chalao|laga\\s+do|chala\\s+do|bajao|baja\\s+do)$"

    const/16 v1, 0x42

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v0, v1, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    const-string v1, "match"

    const-string v3, "cricket"

    const-string v8, "football"

    const-string v10, "game"

    const-string v14, "launch "

    move-object/from16 v19, v2

    const-string v2, "open "

    if-eqz v0, :cond_4e

    invoke-static {v4, v2}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v24

    if-nez v24, :cond_4e

    invoke-static {v4, v14}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v24

    if-nez v24, :cond_4e

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    move-object/from16 v24, v12

    const/4 v12, 0x1

    invoke-virtual {v0, v12}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v12, "(?i)^(hey jarvis|jarvis|please|in|on|at|pe|par)\\s+"

    invoke-static {v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v12

    invoke-static {v5, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v12, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "(?i)^(youtube\\s+(?:pe|par|in|on)?)\\s*"

    invoke-static {v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v12

    invoke-static {v5, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v12, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "(?i)\\s+(ke\\s+gane|ka\\s+gana|song|video|gana)$"

    invoke-static {v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v12

    invoke-static {v5, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v12, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v12

    if-nez v12, :cond_4d

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v12

    move-object/from16 v25, v7

    const/4 v7, 0x1

    if-le v12, v7, :cond_4f

    filled-new-array {v3, v1, v10, v8}, [Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    invoke-virtual {v0, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v11, v9}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v7, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4f

    new-instance v1, LC1/E;

    new-instance v2, LC1/o;

    invoke-direct {v2, v0}, LC1/o;-><init>(Ljava/lang/String;)V

    const-string v0, "YOUTUBE_PLAY_HINGLISH_SUFFIX"

    const v3, 0x3f75c28f    # 0.96f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_4d
    move-object/from16 v25, v7

    goto :goto_23

    :cond_4e
    move-object/from16 v25, v7

    move-object/from16 v24, v12

    :cond_4f
    :goto_23
    const-string v0, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play\\s+(?:my\\s+)?(?:favou?rite\\s+song|favou?rite|song)|(?:mera\\s+)?favou?rite\\s+(?:gana|song)\\s+(?:play\\s+karo|chalao|bajao|laga\\s+do))$"

    invoke-static {v0, v5, v4}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_6c

    const-string v0, "play something i like"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6c

    const-string v0, "play my song"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_50

    goto/16 :goto_32

    :cond_50
    const-string v0, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:play|chalao|laga\\s+do|bajao)\\s+(?:a\\s+|the\\s+)?(?:song\\s+|video\\s+)?(.+)$"

    const/16 v7, 0x42

    invoke-static {v0, v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v7, 0x0

    invoke-static {v0, v7, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    invoke-static {v4, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_52

    invoke-static {v4, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_52

    const-string v1, "store"

    invoke-static {v4, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_52

    invoke-static {v4, v3}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_52

    invoke-static {v4, v8}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_52

    const-string v1, "with"

    invoke-static {v4, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_52

    const-string v1, "talking"

    invoke-static {v4, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_52

    const-string v1, "friend"

    invoke-static {v4, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_52

    const-string v1, "cousin"

    invoke-static {v4, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_52

    invoke-static {v4, v2}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_52

    invoke-static {v4, v14}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_51

    goto :goto_24

    :cond_51
    const/4 v1, 0x0

    goto :goto_25

    :cond_52
    :goto_24
    const/4 v1, 0x1

    :goto_25
    const-string v3, "youtube"

    if-eqz v0, :cond_53

    if-nez v1, :cond_53

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static/range {v23 .. v23}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, v25

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v7, "(?i)^(in|on|at)\\s+youtube\\s+"

    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v7, "(?i)\\s+(on|in|pe|par|from|or|and)\\s+youtube$"

    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v7, "(?i)\\s+(song|video|gana|track|again)$"

    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static/range {v23 .. v23}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_54

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v7

    const/4 v8, 0x1

    if-le v7, v8, :cond_54

    invoke-static {v0, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_54

    const-string v7, "song"

    invoke-static {v0, v7}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_54

    const-string v7, "music"

    invoke-static {v0, v7}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_54

    new-instance v1, LC1/E;

    new-instance v2, LC1/o;

    invoke-direct {v2, v0}, LC1/o;-><init>(Ljava/lang/String;)V

    const-string v0, "YOUTUBE_PLAY"

    const v3, 0x3f733333    # 0.95f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_53
    move-object/from16 v1, v25

    :cond_54
    const-string v0, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+on\\s+youtube|search\\s+in\\s+youtube|search\\s+youtube\\s+for|youtube\\s+pe\\s+search\\s+karo)\\s+(.+)$"

    const/16 v7, 0x42

    invoke-static {v0, v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v8, 0x0

    invoke-static {v0, v8, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    const-string v9, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+for|search)\\s+(.+?)\\s+(?:on|in)\\s+youtube$"

    invoke-static {v9, v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v9

    invoke-static {v5, v9}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v9, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v9

    invoke-static {v15, v9}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v9, v8, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v9

    const-string v10, "^(.+?)\\s+(?:youtube\\s+pe\\s+search\\s+karo|youtube\\s+search\\s+karo)$"

    invoke-static {v10, v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v10

    invoke-static {v5, v10}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v10, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v7

    invoke-static {v15, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v8, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v7

    if-nez v0, :cond_56

    if-nez v9, :cond_55

    move-object v0, v7

    goto :goto_26

    :cond_55
    move-object v0, v9

    :cond_56
    :goto_26
    if-eqz v0, :cond_57

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v7, 0x1

    invoke-virtual {v0, v7}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v7, "(?i)\\s+(on\\s+youtube|in\\s+youtube|pe|par|search\\s+karo)$"

    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_57

    new-instance v1, LC1/E;

    new-instance v2, LC1/w;

    invoke-direct {v2, v0}, LC1/w;-><init>(Ljava/lang/String;)V

    const-string v0, "YOUTUBE_SEARCH"

    const v3, 0x3f75c28f    # 0.96f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_57
    const-string v0, "\\s+dot\\s+"

    const-string v7, "."

    invoke-static {v0, v5, v4, v7, v1}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v7, "\\bdot\\s+(com|org|net|in|io|co|ai|edu|gov|app|dev|me)\\b"

    const-string v8, ".$1"

    invoke-static {v7, v5, v0, v8, v1}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v7, "twenty first"

    const-string v8, "21st"

    invoke-static {v0, v7, v8}, Ls2/r;->C0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v7, "twenty-first"

    invoke-static {v0, v7, v8}, Ls2/r;->C0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v2}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    const-string v9, "in browser"

    const-string v10, "in chrome"

    const-string v12, "website"

    move-object/from16 v17, v11

    const-string v11, "browse "

    move-object/from16 v23, v13

    const-string v13, "go to "

    if-nez v7, :cond_59

    invoke-static {v0, v14}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_59

    invoke-static {v0, v13}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_59

    invoke-static {v0, v11}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_59

    invoke-static {v0, v12}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_59

    const-string v7, "tab"

    invoke-static {v0, v7}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_59

    invoke-static {v0, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_59

    invoke-static {v0, v9}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_58

    goto :goto_27

    :cond_58
    move-object/from16 p2, v3

    const/4 v7, 0x0

    goto :goto_28

    :cond_59
    :goto_27
    move-object/from16 p2, v3

    const/4 v7, 0x1

    :goto_28
    invoke-static {v0}, LE1/a;->a(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v3

    move-object/from16 v25, v10

    const-string v10, ".org"

    move-object/from16 v26, v9

    const-string v9, ".dev"

    move-object/from16 v27, v12

    const-string v12, ".com"

    move-object/from16 v28, v1

    if-eqz v7, :cond_5e

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    move-object/from16 v29, v6

    const/4 v6, 0x1

    if-le v1, v6, :cond_5d

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_5a

    goto/16 :goto_2b

    :cond_5a
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_29
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v0, v12}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_5c

    invoke-static {v0, v9}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_5c

    invoke-static {v0, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_5c

    move-object/from16 v6, v22

    invoke-static {v0, v6}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v22

    if-nez v22, :cond_5c

    move-object/from16 v22, v1

    const-string v1, ".in"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5c

    move-object/from16 v1, v21

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v21

    if-nez v21, :cond_5c

    move-object/from16 v21, v1

    const-string v1, "wersel"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5c

    const-string v1, "vercel"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5c

    const-string v1, "github"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5c

    const-string v1, "chatgpt"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5c

    invoke-static {v0, v8}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_5b

    goto :goto_2a

    :cond_5b
    move-object/from16 v1, v22

    move-object/from16 v22, v6

    goto :goto_29

    :cond_5c
    :goto_2a
    new-instance v0, LC1/E;

    new-instance v1, LC1/l;

    invoke-direct {v1, v3}, LC1/l;-><init>(Ljava/util/List;)V

    const-string v2, "OPEN_MULTIPLE_URLS"

    const v3, 0x3f7ae148    # 0.98f

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_5d
    :goto_2b
    move-object/from16 v6, v22

    goto :goto_2c

    :cond_5e
    move-object/from16 v29, v6

    goto :goto_2b

    :goto_2c
    sget-object v1, Ls2/i;->b:[Ls2/i;

    const-string v1, ".*\\b([a-zA-Z0-9-]+\\.(?:com|org|net|in|io|co|ai|edu|gov|app|dev|me)(?:/[^\\s]*)?)\\b.*"

    const/16 v3, 0x42

    invoke-static {v1, v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v3, 0x0

    invoke-static {v1, v3, v0}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v1

    if-eqz v1, :cond_5f

    if-eqz v7, :cond_5f

    move-object/from16 v3, v16

    invoke-static {v4, v3}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_5f

    move-object/from16 v3, v24

    invoke-static {v4, v3}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_5f

    invoke-virtual {v1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LE1/a;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, LC1/E;

    new-instance v2, LC1/l;

    invoke-static {v0}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {v2, v0}, LC1/l;-><init>(Ljava/util/List;)V

    const-string v0, "WEB_URL"

    const v3, 0x3f7ae148    # 0.98f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_5f
    invoke-static {v0, v2}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_61

    invoke-static {v0, v14}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_61

    invoke-static {v0, v13}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_61

    invoke-static {v0, v11}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_60

    goto :goto_2d

    :cond_60
    move-object/from16 v3, v28

    move-object/from16 v2, v29

    goto :goto_2e

    :cond_61
    :goto_2d
    const-string v1, "(?i)^(open|launch|go to|browse)\\s+(the\\s+)?"

    move-object/from16 v3, v28

    move-object/from16 v2, v29

    invoke-static {v1, v5, v0, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v7, "(?i)^(the\\s+)?(website|site|web)\\s+"

    invoke-static {v7, v5, v1, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v7, "(?i)\\s+(website|site|web|in browser|in chrome)$"

    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v7, v27

    invoke-static {v0, v7}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_62

    const-string v7, "site"

    invoke-static {v0, v7}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_62

    move-object/from16 v7, v26

    invoke-static {v0, v7}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_62

    move-object/from16 v7, v25

    invoke-static {v0, v7}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_62

    invoke-static {v1}, LE1/a;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_63

    :cond_62
    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_63

    invoke-static {v1}, LE1/a;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, LC1/E;

    new-instance v2, LC1/l;

    invoke-static {v0}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {v2, v0}, LC1/l;-><init>(Ljava/util/List;)V

    const-string v0, "WEB_KNOWN_ALIAS"

    const v3, 0x3f7851ec    # 0.97f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_63
    :goto_2e
    const-string v0, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:search\\s+on\\s+google|search\\s+the\\s+web\\s+for|search\\s+google\\s+for|search\\s+for|search|google)\\s+(.+?)(?:\\s+(?:on\\s+google|on\\s+the\\s+web|online|in\\s+browser))?$"

    const/16 v1, 0x42

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v7, "^(.+?)\\s+(?:search\\s+karo|search\\s+kardo|google\\s+karo|google\\s+pe\\s+search\\s+karo)$"

    invoke-static {v7, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v0, v1, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-nez v0, :cond_64

    invoke-virtual {v7, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0, v1, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    :cond_64
    if-eqz v0, :cond_66

    move-object/from16 v1, p2

    invoke-static {v4, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_66

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    const-string v1, "(?i)\\s*(on google|on the web|on the internet|online|on browser|pe search karo|search karo|please)$"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v7, v23

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_65

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v8, 0x1

    if-le v1, v8, :cond_65

    const-string v1, "here"

    const-string v8, "it"

    const-string v11, "this"

    const-string v13, "that"

    move-object/from16 v14, v19

    filled-new-array {v14, v1, v8, v11, v13}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    move-object/from16 v13, v17

    move-object/from16 v11, v20

    invoke-static {v8, v11, v0, v8, v13}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v1, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_67

    new-instance v1, LC1/E;

    new-instance v2, LC1/v;

    invoke-direct {v2, v0}, LC1/v;-><init>(Ljava/lang/String;)V

    const-string v0, "WEB_SEARCH"

    const v3, 0x3f733333    # 0.95f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_65
    move-object/from16 v13, v17

    move-object/from16 v11, v20

    goto :goto_2f

    :cond_66
    move-object/from16 v13, v17

    move-object/from16 v11, v20

    move-object/from16 v7, v23

    :cond_67
    :goto_2f
    const-string v0, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:go\\s+to\\s+background|go\\s+background|go\\s+in\\s+background|go\\s+in\\s+the\\s+background|minimize|go\\s+to\\s+home\\s+screen|go\\s+home|background\\s+me\\s+jao|background\\s+mein\\s+jao|background\\s+ki\\s+vellu|background\\s+po|background\\s+ch\\s+jao|background\\s+la\\s+ja|background\\s+e\\s+jao|send\\s+to\\s+background|go\\s+to\\s+sleep|sleep\\s+jarvis|enter\\s+standby|standby\\s+mode|so\\s+jao|paduko|sleep)$"

    const/16 v1, 0x42

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    move-result v0

    if-eqz v0, :cond_68

    new-instance v0, LC1/E;

    sget-object v1, LC1/i;->a:LC1/i;

    const-string v2, "GO_TO_BACKGROUND"

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_68
    const-string v0, "^(?:please\\s+|can you\\s+|could you\\s+|just\\s+)?(?:open|launch)\\s+(?:the\\s+)?([a-zA-Z0-9\\s]+)$"

    const/16 v1, 0x42

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v0, v1, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_6b

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "(?i)\\s+(app|application|please|for me|now)$"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v30, "background"

    const-string v31, "tab"

    const-string v22, "door"

    const-string v23, "window"

    const-string v24, "gate"

    const-string v25, "bottle"

    const-string v26, "box"

    const-string v27, "bag"

    const-string v28, "something"

    const-string v29, "anything"

    const-string v32, "website"

    const-string v33, "site"

    filled-new-array/range {v22 .. v33}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v12}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_6a

    invoke-static {v0, v9}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_6a

    invoke-static {v0, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_6a

    invoke-static {v0, v6}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_6a

    move-object/from16 v2, v21

    invoke-static {v0, v2}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_6a

    invoke-static {v0}, LE1/a;->b(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_69

    goto :goto_30

    :cond_69
    const/16 v18, 0x0

    goto :goto_31

    :cond_6a
    :goto_30
    const/16 v18, 0x1

    :goto_31
    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_6b

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v2, v11, v0, v2, v13}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6b

    if-nez v18, :cond_6b

    new-instance v1, LC1/E;

    new-instance v2, LC1/k;

    invoke-direct {v2, v0}, LC1/k;-><init>(Ljava/lang/String;)V

    const-string v0, "OPEN_APP"

    const v3, 0x3f733333    # 0.95f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_6b
    new-instance v0, LC1/E;

    invoke-direct {v0}, LC1/E;-><init>()V

    return-object v0

    :cond_6c
    :goto_32
    new-instance v0, LC1/E;

    new-instance v1, LC1/o;

    const-string v2, "my favorite song"

    invoke-direct {v1, v2}, LC1/o;-><init>(Ljava/lang/String;)V

    const-string v2, "YOUTUBE_PLAY_FAVORITE"

    const v3, 0x3f7ae148    # 0.98f

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_33
    new-instance v0, LC1/E;

    sget-object v1, LC1/s;->a:LC1/s;

    const-string v2, "MEMORY_RECALL_ROUTINE"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_34
    new-instance v0, LC1/E;

    sget-object v1, LC1/r;->a:LC1/r;

    const-string v2, "MEMORY_RECALL_FAVORITE_SONG"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_35
    new-instance v0, LC1/E;

    sget-object v1, LC1/q;->a:LC1/q;

    const-string v2, "MEMORY_RECALL_BIRTHDAY"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_36
    new-instance v0, LC1/E;

    sget-object v1, LC1/A;->a:LC1/A;

    const-string v2, "MEMORY_WHAT"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_37
    const-string v1, "(?i)^(hey jarvis|jarvis|please)?\\s*(forget that|forget my|forget about|forget)\\s*"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, LC1/E;

    new-instance v2, LC1/h;

    invoke-direct {v2, v0}, LC1/h;-><init>(Ljava/lang/String;)V

    const-string v0, "MEMORY_FORGET"

    const v3, 0x3f733333    # 0.95f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :goto_38
    const-string v1, "(?i)^(hey jarvis|jarvis|please)?\\s*(remember that|remember)\\s*"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, LC1/E;

    new-instance v2, LC1/t;

    invoke-direct {v2, v0}, LC1/t;-><init>(Ljava/lang/String;)V

    const-string v0, "MEMORY_REMEMBER"

    const v3, 0x3f733333    # 0.95f

    invoke-direct {v1, v2, v3, v0}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v1

    :cond_6d
    :goto_39
    new-instance v0, LC1/E;

    sget-object v1, LC1/p;->a:LC1/p;

    const-string v2, "MEDIA_PREVIOUS"

    const v3, 0x3f7ae148    # 0.98f

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_3a
    new-instance v0, LC1/E;

    sget-object v1, LC1/j;->a:LC1/j;

    const-string v2, "MEDIA_NEXT"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_3b
    new-instance v0, LC1/E;

    sget-object v1, LC1/u;->a:LC1/u;

    const-string v2, "MEDIA_RESUME"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_3c
    new-instance v0, LC1/E;

    sget-object v1, LC1/m;->a:LC1/m;

    const-string v2, "MEDIA_PAUSE"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_6e
    :goto_3d
    new-instance v0, LC1/E;

    new-instance v1, LC1/z;

    const/16 v2, 0x64

    invoke-direct {v1, v2}, LC1/z;-><init>(I)V

    const-string v2, "VOLUME_MAX"

    const v3, 0x3f733333    # 0.95f

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_3e
    new-instance v0, LC1/E;

    new-instance v1, LC1/z;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LC1/z;-><init>(I)V

    const-string v2, "VOLUME_MUTE"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_3f
    new-instance v0, LC1/E;

    new-instance v1, LC1/z;

    const/4 v4, -0x1

    const/4 v5, 0x1

    invoke-direct {v1, v2, v4, v5}, LC1/z;-><init>(IIZ)V

    const-string v2, "VOLUME_DOWN"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_40
    new-instance v0, LC1/E;

    new-instance v1, LC1/z;

    invoke-direct {v1, v2, v5, v5}, LC1/z;-><init>(IIZ)V

    const-string v2, "VOLUME_UP"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_41
    new-instance v0, LC1/E;

    new-instance v1, LC1/d;

    invoke-direct {v1, v2}, LC1/d;-><init>(I)V

    const-string v2, "BRIGHTNESS_MIN"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_42
    new-instance v0, LC1/E;

    new-instance v1, LC1/d;

    const/16 v2, 0x64

    invoke-direct {v1, v2}, LC1/d;-><init>(I)V

    const-string v2, "BRIGHTNESS_MAX"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_43
    new-instance v0, LC1/E;

    new-instance v1, LC1/d;

    const/16 v2, -0x14

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-direct {v1, v4, v2, v5}, LC1/d;-><init>(IIZ)V

    const-string v2, "BRIGHTNESS_DOWN"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_44
    new-instance v0, LC1/E;

    new-instance v1, LC1/d;

    const/16 v2, 0x14

    invoke-direct {v1, v4, v2, v5}, LC1/d;-><init>(IIZ)V

    const-string v2, "BRIGHTNESS_UP"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_6f
    :goto_45
    new-instance v0, LC1/E;

    sget-object v1, LC1/y;->a:LC1/y;

    const-string v2, "YOUTUBE_FULLSCREEN"

    const v3, 0x3f7851ec    # 0.97f

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :cond_70
    :goto_46
    new-instance v0, LC1/E;

    new-instance v1, LC1/g;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LC1/g;-><init>(Z)V

    const-string v2, "FLASH_OFF"

    const v3, 0x3f7ae148    # 0.98f

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :goto_47
    new-instance v0, LC1/E;

    new-instance v1, LC1/g;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, LC1/g;-><init>(Z)V

    const-string v2, "FLASH_ON"

    invoke-direct {v0, v1, v3, v2}, LC1/E;-><init>(LS2/a;FLjava/lang/String;)V

    return-object v0

    :sswitch_data_0
    .sparse-switch
        -0x2dbc5336 -> :sswitch_d
        -0x19c26ab6 -> :sswitch_c
        -0x4701bd7 -> :sswitch_b
        0xbc2e527 -> :sswitch_a
        0x143a7105 -> :sswitch_9
        0x22d4671c -> :sswitch_8
        0x31a94abb -> :sswitch_7
        0x343e51fc -> :sswitch_6
        0x3fdebe5b -> :sswitch_5
        0x5a9bcb20 -> :sswitch_4
        0x5d856c93 -> :sswitch_3
        0x6c806bf7 -> :sswitch_2
        0x6c98bd81 -> :sswitch_1
        0x6ffbe8ef -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        -0x7d78f2ed -> :sswitch_1d
        -0x4f608bae -> :sswitch_1c
        -0x2ad68255 -> :sswitch_1b
        0x183c5ae9 -> :sswitch_1a
        0x1ed58286 -> :sswitch_19
        0x28c6e3cd -> :sswitch_18
        0x393dd135 -> :sswitch_17
        0x3c880a86 -> :sswitch_16
        0x41326593 -> :sswitch_15
        0x473e534b -> :sswitch_14
        0x5003f311 -> :sswitch_13
        0x51b928ec -> :sswitch_12
        0x61f31938 -> :sswitch_11
        0x67cb1ed0 -> :sswitch_10
        0x7631c588 -> :sswitch_f
        0x76444bd4 -> :sswitch_e
    .end sparse-switch

    :sswitch_data_2
    .sparse-switch
        -0x56c57d7e -> :sswitch_24
        -0x166da773 -> :sswitch_23
        0x1105ba51 -> :sswitch_22
        0x3fdc9d51 -> :sswitch_21
        0x5004f0fe -> :sswitch_20
        0x6c99c04c -> :sswitch_1f
        0x7631cd15 -> :sswitch_1e
    .end sparse-switch

    :sswitch_data_3
    .sparse-switch
        -0x395e005d -> :sswitch_2c
        0x10ba16df -> :sswitch_2b
        0x1bfb2b7f -> :sswitch_2a
        0x4cf6773f -> :sswitch_29
        0x500dcd17 -> :sswitch_28
        0x634f1681 -> :sswitch_27
        0x6c7a2461 -> :sswitch_26
        0x7631ce03 -> :sswitch_25
    .end sparse-switch

    :sswitch_data_4
    .sparse-switch
        -0x7edbee9f -> :sswitch_40
        -0x73bf6215 -> :sswitch_3f
        -0x6148e5b9 -> :sswitch_3e
        -0x4161b881 -> :sswitch_3d
        -0x400565bb -> :sswitch_3c
        -0x3a296b6a -> :sswitch_3b
        -0x2e96bdc2 -> :sswitch_3a
        -0x2da52b78 -> :sswitch_39
        -0x1cd85d48 -> :sswitch_38
        -0x12d367a4 -> :sswitch_37
        -0xe6ef93e -> :sswitch_36
        0xce9a5ce -> :sswitch_35
        0x22fa0c37 -> :sswitch_34
        0x3a2a5325 -> :sswitch_33
        0x42f5a25d -> :sswitch_32
        0x473ca462 -> :sswitch_31
        0x4ca6be73 -> :sswitch_30
        0x518e084e -> :sswitch_2f
        0x6660154c -> :sswitch_2e
        0x67ddef4c -> :sswitch_2d
    .end sparse-switch

    :sswitch_data_5
    .sparse-switch
        -0x7f8ba5bc -> :sswitch_56
        -0x7c41a733 -> :sswitch_55
        -0x76090ee7 -> :sswitch_54
        -0x6979afd8 -> :sswitch_53
        -0x605b02da -> :sswitch_52
        -0x5ca20c2f -> :sswitch_51
        -0x4ebdc195 -> :sswitch_50
        -0x4d944aa2 -> :sswitch_4f
        -0x37a27218 -> :sswitch_4e
        -0x357661a9 -> :sswitch_4d
        -0x32ea64ec -> :sswitch_4c
        -0x1d33a07f -> :sswitch_4b
        -0x17e862ed -> :sswitch_4a
        -0x1123211c -> :sswitch_49
        -0x1042afe -> :sswitch_48
        0x273e75e1 -> :sswitch_47
        0x2810b7e7 -> :sswitch_46
        0x311278dc -> :sswitch_45
        0x5327fb3a -> :sswitch_44
        0x58da6eac -> :sswitch_43
        0x5ed66935 -> :sswitch_42
        0x75f984a3 -> :sswitch_41
    .end sparse-switch

    :sswitch_data_6
    .sparse-switch
        -0x74cdb5f0 -> :sswitch_61
        -0x5dc3e0ff -> :sswitch_60
        -0x37a39085 -> :sswitch_5f
        -0x37989812 -> :sswitch_5e
        -0x17e9815a -> :sswitch_5d
        0x335219 -> :sswitch_5c
        0x192a1a8d -> :sswitch_5b
        0x2067028e -> :sswitch_5a
        0x543f5092 -> :sswitch_59
        0x54f690c6 -> :sswitch_58
        0x7b49bba5 -> :sswitch_57
    .end sparse-switch

    :sswitch_data_7
    .sparse-switch
        -0x5ca204a2 -> :sswitch_68
        -0x59fa8ae6 -> :sswitch_67
        -0x3b000235 -> :sswitch_66
        -0x37a1742b -> :sswitch_65
        0x152aa8f4 -> :sswitch_64
        0x4f329156 -> :sswitch_63
        0x54f8ad20 -> :sswitch_62
    .end sparse-switch

    :sswitch_data_8
    .sparse-switch
        -0x6b0eadf0 -> :sswitch_6f
        -0xedc1afb -> :sswitch_6e
        0x65825f6 -> :sswitch_6d
        0x2143b80c -> :sswitch_6c
        0x21bcde62 -> :sswitch_6b
        0x3cf7577b -> :sswitch_6a
        0x3d707dd1 -> :sswitch_69
    .end sparse-switch

    :sswitch_data_9
    .sparse-switch
        -0x77d42f52 -> :sswitch_76
        -0x6f3848c5 -> :sswitch_75
        -0x37b237d3 -> :sswitch_74
        0x2223472 -> :sswitch_73
        0x6b394183 -> :sswitch_72
        0x77a401b5 -> :sswitch_71
        0x7cd8d574 -> :sswitch_70
    .end sparse-switch

    :sswitch_data_a
    .sparse-switch
        -0x73632fa1 -> :sswitch_7d
        0x338af3 -> :sswitch_7c
        0x35e57f -> :sswitch_7b
        0x45153a22 -> :sswitch_7a
        0x5da14dde -> :sswitch_79
        0x5db9710e -> :sswitch_78
        0x7961f09f -> :sswitch_77
    .end sparse-switch

    :sswitch_data_b
    .sparse-switch
        -0x57c9951e -> :sswitch_83
        -0x57b171ee -> :sswitch_82
        -0x4bec4509 -> :sswitch_81
        -0x49bb959d -> :sswitch_80
        -0x13599362 -> :sswitch_7f
        0x7fcb91f -> :sswitch_7e
    .end sparse-switch
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 3

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toLowerCase(...)"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ls2/q;->x0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0x64

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result p0

    invoke-static {p0, v2, v1}, La/a;->m(III)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "silence"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto/16 :goto_0

    :sswitch_1
    const-string v0, "seventy"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 p0, 0x46

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto/16 :goto_1

    :sswitch_2
    const-string v0, "hundred"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto/16 :goto_0

    :sswitch_3
    const-string v0, "minimum"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto/16 :goto_0

    :sswitch_4
    const-string v0, "highest"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto/16 :goto_0

    :sswitch_5
    const-string v0, "maximum"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto/16 :goto_0

    :sswitch_6
    const-string v0, "quarter"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_7

    goto/16 :goto_0

    :sswitch_7
    const-string v0, "sixty"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 p0, 0x3c

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto/16 :goto_1

    :sswitch_8
    const-string v0, "forty"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 p0, 0x28

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto/16 :goto_1

    :sswitch_9
    const-string v0, "fifty"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto/16 :goto_0

    :sswitch_a
    const-string v0, "zero"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto/16 :goto_0

    :sswitch_b
    const-string v0, "mute"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto/16 :goto_0

    :sswitch_c
    const-string v0, "half"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 p0, 0x32

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto/16 :goto_1

    :sswitch_d
    const-string v0, "full"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto/16 :goto_0

    :sswitch_e
    const-string v0, "ten"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 p0, 0xa

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto/16 :goto_1

    :sswitch_f
    const-string v0, "off"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto/16 :goto_0

    :sswitch_10
    const-string v0, "nil"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto/16 :goto_0

    :sswitch_11
    const-string v0, "min"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto/16 :goto_0

    :sswitch_12
    const-string v0, "max"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto/16 :goto_0

    :cond_6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto/16 :goto_1

    :sswitch_13
    const-string v0, "twenty five"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_7

    goto :goto_0

    :cond_7
    const/16 p0, 0x19

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto :goto_1

    :sswitch_14
    const-string v0, "twenty"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8

    goto :goto_0

    :cond_8
    const/16 p0, 0x14

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto :goto_1

    :sswitch_15
    const-string v0, "thirty"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_9

    goto :goto_0

    :cond_9
    const/16 p0, 0x1e

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto :goto_1

    :sswitch_16
    const-string v0, "ninety"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_a

    goto :goto_0

    :cond_a
    const/16 p0, 0x5a

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto :goto_1

    :sswitch_17
    const-string v0, "lowest"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto :goto_0

    :cond_b
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto :goto_1

    :sswitch_18
    const-string v0, "seventy five"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_c

    goto :goto_0

    :cond_c
    const/16 p0, 0x4b

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto :goto_1

    :sswitch_19
    const-string v0, "eighty"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_d

    :goto_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_d
    const/16 p0, 0x50

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    :goto_1
    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x4dae7e36 -> :sswitch_19
        -0x489cd540 -> :sswitch_18
        -0x4160ca4e -> :sswitch_17
        -0x3e4fbd49 -> :sswitch_16
        -0x3422d61e -> :sswitch_15
        -0x3351560f -> :sswitch_14
        -0xfba347f -> :sswitch_13
        0x1a564 -> :sswitch_12
        0x1a652 -> :sswitch_11
        0x1aa11 -> :sswitch_10
        0x1ad6f -> :sswitch_f
        0x1c01d -> :sswitch_e
        0x30228f -> :sswitch_d
        0x30c033 -> :sswitch_c
        0x335219 -> :sswitch_b
        0x38fea8 -> :sswitch_a
        0x5cea5c8 -> :sswitch_9
        0x5d18d0e -> :sswitch_8
        0x6861ae7 -> :sswitch_7
        0x26d3a2ac -> :sswitch_6
        0x3259b620 -> :sswitch_5
        0x369130a4 -> :sswitch_4
        0x3f73900e -> :sswitch_3
        0x4b6c5a2e -> :sswitch_2
        0x76747f52 -> :sswitch_1
        0x7cbaf4a1 -> :sswitch_0
    .end sparse-switch
.end method
