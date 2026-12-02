.class public final LB2/g;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LB2/g;->b:I

    iput-object p2, p0, LB2/g;->c:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LB2/g;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Throwable;

    sget-object p1, LX1/j;->a:LX1/j;

    iget-object v0, p0, LB2/g;->c:Ljava/lang/Object;

    check-cast v0, Lt2/g;

    invoke-virtual {v0, p1}, Lt2/g;->resumeWith(Ljava/lang/Object;)V

    return-object p1

    :pswitch_0
    check-cast p1, Lp2/c;

    const-string v0, "it"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LB2/g;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v0, p1}, Ls2/j;->c1(Ljava/lang/String;Lp2/c;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, LB2/g;->c:Ljava/lang/Object;

    check-cast v0, LY1/c;

    if-ne p1, v0, :cond_0

    const-string p1, "(this Collection)"

    goto :goto_0

    :cond_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, LB2/g;->c:Ljava/lang/Object;

    check-cast p1, LB2/i;

    invoke-virtual {p1}, LB2/i;->b()V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
