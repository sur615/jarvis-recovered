.class public final Lt2/F;
.super Lt2/c0;
.source "SourceFile"


# instance fields
.field public final synthetic f:I

.field public final g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, Lt2/F;->f:I

    invoke-direct {p0}, Ly2/k;-><init>()V

    iput-object p2, p0, Lt2/F;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Throwable;)V
    .locals 1

    iget v0, p0, Lt2/F;->f:I

    packed-switch v0, :pswitch_data_0

    sget-object p1, LX1/j;->a:LX1/j;

    iget-object v0, p0, Lt2/F;->g:Ljava/lang/Object;

    check-cast v0, Lt2/g;

    invoke-virtual {v0, p1}, Lt2/g;->resumeWith(Ljava/lang/Object;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lt2/F;->g:Ljava/lang/Object;

    check-cast v0, Lt2/V;

    invoke-interface {v0, p1}, Lt2/V;->d(Ljava/lang/Throwable;)V

    return-void

    :pswitch_1
    iget-object p1, p0, Lt2/F;->g:Ljava/lang/Object;

    check-cast p1, Lt2/E;

    invoke-interface {p1}, Lt2/E;->a()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
