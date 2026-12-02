.class public final LV1/u;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LC2/t;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LC2/s;

    invoke-direct {v0}, LC2/s;-><init>()V

    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v2, 0x5

    invoke-virtual {v0, v2, v3, v1}, LC2/s;->a(JLjava/util/concurrent/TimeUnit;)V

    invoke-virtual {v0, v2, v3, v1}, LC2/s;->b(JLjava/util/concurrent/TimeUnit;)V

    new-instance v1, LC2/t;

    invoke-direct {v1, v0}, LC2/t;-><init>(LC2/s;)V

    sput-object v1, LV1/u;->a:LC2/t;

    return-void
.end method

.method public static final a(Landroid/content/Context;Ld2/c;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p1, LV1/r;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LV1/r;

    iget v1, v0, LV1/r;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LV1/r;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, LV1/r;

    invoke-direct {v0, p1}, Ld2/c;-><init>(Lb2/d;)V

    :goto_0
    iget-object p1, v0, LV1/r;->c:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, LV1/r;->d:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LV1/r;->b:Landroid/location/Location;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    const-string p1, "location"

    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    instance-of p1, p0, Landroid/location/LocationManager;

    const/4 v2, 0x0

    if-eqz p1, :cond_3

    check-cast p0, Landroid/location/LocationManager;

    goto :goto_1

    :cond_3
    move-object p0, v2

    :goto_1
    if-nez p0, :cond_4

    move-object v1, v2

    goto/16 :goto_6

    :cond_4
    const-string p1, "gps"

    const-string v4, "network"

    const-string v5, "passive"

    filled-new-array {p1, v4, v5}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v4, v2

    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    :try_start_0
    invoke-virtual {p0, v5}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-virtual {p0, v5}, Landroid/location/LocationManager;->getLastKnownLocation(Ljava/lang/String;)Landroid/location/Location;

    move-result-object v6

    if-eqz v6, :cond_5

    if-eqz v4, :cond_6

    invoke-virtual {v6}, Landroid/location/Location;->getTime()J

    move-result-wide v7

    invoke-virtual {v4}, Landroid/location/Location;->getTime()J

    move-result-wide v9
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    cmp-long v5, v7, v9

    if-lez v5, :cond_5

    goto :goto_3

    :catch_0
    move-exception v6

    goto :goto_4

    :cond_6
    :goto_3
    move-object v4, v6

    goto :goto_2

    :goto_4
    invoke-virtual {v6}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Error querying provider "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ": "

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "LocationWeatherHelper"

    invoke-static {v6, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    move-result v5

    invoke-static {v5}, Ld2/f;->b(I)Ljava/lang/Integer;

    goto :goto_2

    :cond_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    const p1, 0xdbba0

    int-to-long v7, p1

    sub-long/2addr v5, v7

    if-eqz v4, :cond_8

    invoke-virtual {v4}, Landroid/location/Location;->getTime()J

    move-result-wide v7

    cmp-long p1, v7, v5

    if-lez p1, :cond_8

    move-object v1, v4

    goto :goto_6

    :cond_8
    new-instance p1, LV1/t;

    invoke-direct {p1, p0, v2}, LV1/t;-><init>(Landroid/location/LocationManager;Lb2/d;)V

    iput-object v4, v0, LV1/r;->b:Landroid/location/Location;

    iput v3, v0, LV1/r;->d:I

    const-wide/16 v2, 0xfa0

    invoke-static {v2, v3, p1, v0}, Lt2/v;->A(JLk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_9

    goto :goto_6

    :cond_9
    move-object p0, v4

    :goto_5
    check-cast p1, Landroid/location/Location;

    if-nez p1, :cond_a

    move-object v1, p0

    goto :goto_6

    :cond_a
    move-object v1, p1

    :goto_6
    return-object v1
.end method

.method public static b(I)LX1/d;
    .locals 3

    const v0, 0x7f0800fc

    if-eqz p0, :cond_5

    const/4 v1, 0x1

    if-eq p0, v1, :cond_4

    const/4 v1, 0x2

    const v2, 0x7f0800f9

    if-eq p0, v1, :cond_3

    const/4 v1, 0x3

    if-eq p0, v1, :cond_2

    const/16 v1, 0x55

    if-eq p0, v1, :cond_1

    const/16 v1, 0x56

    if-eq p0, v1, :cond_1

    const/16 v1, 0x5f

    if-eq p0, v1, :cond_0

    const/16 v1, 0x60

    if-eq p0, v1, :cond_0

    const v1, 0x7f0800fb

    sparse-switch p0, :sswitch_data_0

    packed-switch p0, :pswitch_data_0

    packed-switch p0, :pswitch_data_1

    packed-switch p0, :pswitch_data_2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Clear"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_0
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Rain Showers"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Freezing Rain"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_2
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Freezing Drizzle"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_0

    :sswitch_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Snow"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_3
    :sswitch_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Rain"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_4
    :sswitch_2
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Drizzle"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :sswitch_3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Foggy"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    :sswitch_4
    const p0, 0x7f0800fd

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Thunderstorm"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Snow Showers"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Overcast"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Partly Cloudy"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Mainly Clear"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-instance v0, LX1/d;

    const-string v1, "Clear Sky"

    invoke-direct {v0, v1, p0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    return-object v0

    :sswitch_data_0
    .sparse-switch
        0x2d -> :sswitch_3
        0x30 -> :sswitch_3
        0x33 -> :sswitch_2
        0x35 -> :sswitch_2
        0x3d -> :sswitch_1
        0x3f -> :sswitch_1
        0x47 -> :sswitch_0
        0x49 -> :sswitch_0
        0x4b -> :sswitch_0
        0x4d -> :sswitch_0
        0x63 -> :sswitch_4
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x37
        :pswitch_4
        :pswitch_2
        :pswitch_2
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x41
        :pswitch_3
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x50
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
