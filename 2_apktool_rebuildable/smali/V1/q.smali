.class public final LV1/q;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LV1/q;->c:Landroid/content/Context;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LV1/q;

    iget-object v0, p0, LV1/q;->c:Landroid/content/Context;

    invoke-direct {p1, v0, p2}, LV1/q;-><init>(Landroid/content/Context;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LV1/q;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LV1/q;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LV1/q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v2, v1, LV1/q;->b:I

    iget-object v3, v1, LV1/q;->c:Landroid/content/Context;

    const/4 v4, 0x0

    const/4 v5, 0x1

    const-string v6, "LocationWeatherHelper"

    if-eqz v2, :cond_1

    if-ne v2, v5, :cond_0

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v2, p1

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    const-string v2, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v3, v2}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_3

    const-string v2, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {v3, v2}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    const-string v0, "Location permission not granted"

    invoke-static {v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    return-object v4

    :cond_3
    :goto_0
    sget-object v2, LV1/u;->a:LC2/t;

    iput v5, v1, LV1/q;->b:I

    invoke-static {v3, v1}, LV1/u;->a(Landroid/content/Context;Ld2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    check-cast v2, Landroid/location/Location;

    if-nez v2, :cond_5

    const-string v0, "No device location available; refusing to show weather for a hard-coded location"

    invoke-static {v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    return-object v4

    :cond_5
    invoke-virtual {v2}, Landroid/location/Location;->getLatitude()D

    move-result-wide v13

    invoke-virtual {v2}, Landroid/location/Location;->getLongitude()D

    move-result-wide v10

    sget-object v0, LV1/u;->a:LC2/t;

    const-string v2, "My Location"

    :try_start_0
    new-instance v7, Landroid/location/Geocoder;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    invoke-direct {v7, v3, v0}, Landroid/location/Geocoder;-><init>(Landroid/content/Context;Ljava/util/Locale;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    const/16 v3, 0x21

    if-lt v0, v3, :cond_8

    const/4 v12, 0x1

    move-wide v8, v13

    move-wide v15, v10

    :try_start_1
    invoke-virtual/range {v7 .. v12}, Landroid/location/Geocoder;->getFromLocation(DDI)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-static {v0}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/location/Address;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/location/Address;->getLocality()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_7

    invoke-virtual {v0}, Landroid/location/Address;->getSubAdminArea()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_7

    invoke-virtual {v0}, Landroid/location/Address;->getAdminArea()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_6

    goto :goto_2

    :cond_6
    move-object v2, v0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_3

    :cond_7
    move-object v2, v3

    goto :goto_2

    :cond_8
    move-wide v15, v10

    const/4 v12, 0x1

    move-wide v8, v13

    invoke-virtual/range {v7 .. v12}, Landroid/location/Geocoder;->getFromLocation(DDI)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-static {v0}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/location/Address;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/location/Address;->getLocality()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_7

    invoke-virtual {v0}, Landroid/location/Address;->getSubAdminArea()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_7

    invoke-virtual {v0}, Landroid/location/Address;->getAdminArea()Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-nez v0, :cond_6

    :cond_9
    :goto_2
    move-object v12, v2

    goto :goto_4

    :catch_1
    move-exception v0

    move-wide v15, v10

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "Geocoder failed: "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    :goto_4
    sget-object v0, LV1/u;->a:LC2/t;

    const-string v0, "Feels "

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "https://api.open-meteo.com/v1/forecast?latitude="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v13, v14}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v3, "&longitude="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide v7, v15

    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v3, "&current=temperature_2m,relative_humidity_2m,apparent_temperature,weather_code&daily=temperature_2m_max,temperature_2m_min&timezone=auto"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v3, LB/j;

    const/4 v5, 0x3

    invoke-direct {v3, v5}, LB/j;-><init>(I)V

    invoke-virtual {v3, v2}, LB/j;->J(Ljava/lang/String;)V

    invoke-virtual {v3}, LB/j;->c()LI1/g;

    move-result-object v2

    :try_start_2
    sget-object v3, LV1/u;->a:LC2/t;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LG2/j;

    const/4 v7, 0x0

    invoke-direct {v5, v3, v2, v7}, LG2/j;-><init>(LC2/t;LI1/g;Z)V

    invoke-virtual {v5}, LG2/j;->e()LC2/w;

    move-result-object v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    :try_start_3
    invoke-virtual {v2}, LC2/w;->b()Z

    move-result v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-nez v3, :cond_a

    :try_start_4
    invoke-static {v2, v4}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto/16 :goto_b

    :catch_2
    move-exception v0

    move-object v1, v4

    goto/16 :goto_a

    :cond_a
    :try_start_5
    iget-object v3, v2, LC2/w;->h:LC2/x;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    if-eqz v3, :cond_d

    :try_start_6
    invoke-virtual {v3}, LC2/x;->f()Ljava/lang/String;

    move-result-object v3

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v3, "current"

    invoke-virtual {v5, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v8, "temperature_2m"

    invoke-virtual {v3, v8}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    move-result-wide v8

    const-string v10, "apparent_temperature"

    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    move-result-wide v10

    const-string v13, "relative_humidity_2m"

    invoke-virtual {v3, v13}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v13

    const-string v14, "weather_code"

    invoke-virtual {v3, v14}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v3

    const-string v14, "daily"

    invoke-virtual {v5, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-eqz v5, :cond_b

    :try_start_7
    const-string v14, "temperature_2m_max"

    invoke-virtual {v5, v14}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v14

    if-eqz v14, :cond_b

    invoke-virtual {v14, v7, v8, v9}, Lorg/json/JSONArray;->optDouble(ID)D

    move-result-wide v14
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception v0

    move-object v3, v0

    move-object v1, v4

    goto/16 :goto_9

    :cond_b
    move-wide v14, v8

    :goto_5
    if-eqz v5, :cond_c

    :try_start_8
    const-string v4, "temperature_2m_min"

    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v4

    if-eqz v4, :cond_c

    invoke-virtual {v4, v7, v8, v9}, Lorg/json/JSONArray;->optDouble(ID)D

    move-result-wide v4

    goto :goto_6

    :catchall_1
    move-exception v0

    move-object v3, v0

    const/4 v1, 0x0

    goto/16 :goto_9

    :cond_c
    move-wide v4, v8

    :goto_6
    invoke-static {v3}, LV1/u;->b(I)LX1/d;

    move-result-object v3

    iget-object v7, v3, LX1/d;->b:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v3, v3, LX1/d;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-static {v8, v9}, Ljava/lang/Math;->round(D)J

    move-result-wide v8

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v8, "\u00b0C"

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " \u2022 "

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v10, v11}, Ljava/lang/Math;->round(D)J

    move-result-wide v10

    invoke-static {v14, v15}, Ljava/lang/Math;->round(D)J

    move-result-wide v14

    invoke-static {v4, v5}, Ljava/lang/Math;->round(D)J

    move-result-wide v4

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "\u00b0 \u2022 H "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "\u00b0 L "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "\u00b0 \u2022 "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "% humidity"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    new-instance v0, LV1/v;

    move-object v7, v0

    move v11, v3

    invoke-direct/range {v7 .. v12}, LV1/v;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    const/4 v1, 0x0

    :try_start_9
    invoke-static {v2, v1}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3

    move-object v4, v0

    goto :goto_b

    :catch_3
    move-exception v0

    const/4 v1, 0x0

    goto :goto_a

    :cond_d
    move-object v1, v4

    :try_start_a
    invoke-static {v2, v1}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_4

    :goto_7
    move-object v4, v1

    goto :goto_b

    :catch_4
    move-exception v0

    goto :goto_a

    :goto_8
    move-object v3, v0

    goto :goto_9

    :catchall_2
    move-exception v0

    move-object v1, v4

    goto :goto_8

    :goto_9
    :try_start_b
    throw v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    :catchall_3
    move-exception v0

    move-object v4, v0

    :try_start_c
    invoke-static {v2, v3}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v4
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_4

    :goto_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Failed to fetch weather from Open-Meteo: "

    invoke-static {v2, v0, v6}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_7

    :goto_b
    return-object v4
.end method
