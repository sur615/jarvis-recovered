.class public final Lt2/o;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# static fields
.field public static final c:Lt2/o;

.field public static final d:Lt2/o;


# instance fields
.field public final synthetic b:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Lt2/o;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lt2/o;-><init>(II)V

    sput-object v0, Lt2/o;->c:Lt2/o;

    new-instance v0, Lt2/o;

    const/4 v1, 0x2

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lt2/o;-><init>(II)V

    sput-object v0, Lt2/o;->d:Lt2/o;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Lt2/o;->b:I

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lt2/o;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lb2/i;

    check-cast p2, Lb2/g;

    invoke-interface {p1, p2}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    check-cast p2, Lb2/g;

    return-object p1

    :pswitch_1
    check-cast p1, Lb2/i;

    check-cast p2, Lb2/g;

    invoke-interface {p1, p2}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
