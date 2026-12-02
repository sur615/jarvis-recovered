.class public final Lt2/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/g;
.implements Lb2/h;


# static fields
.field public static final b:Lt2/u0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt2/u0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lt2/u0;->b:Lt2/u0;

    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final get(Lb2/h;)Lb2/g;
    .locals 0

    invoke-static {p0, p1}, LS2/a;->v(Lb2/g;Lb2/h;)Lb2/g;

    move-result-object p1

    return-object p1
.end method

.method public final getKey()Lb2/h;
    .locals 0

    return-object p0
.end method

.method public final minusKey(Lb2/h;)Lb2/i;
    .locals 0

    invoke-static {p0, p1}, LS2/a;->H(Lb2/g;Lb2/h;)Lb2/i;

    move-result-object p1

    return-object p1
.end method

.method public final plus(Lb2/i;)Lb2/i;
    .locals 0

    invoke-static {p0, p1}, LS2/a;->M(Lb2/g;Lb2/i;)Lb2/i;

    move-result-object p1

    return-object p1
.end method
