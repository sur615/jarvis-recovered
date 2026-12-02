.class public final LU1/e;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:[B

.field public final synthetic d:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;


# direct methods
.method public constructor <init>([BLcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LU1/e;->c:[B

    iput-object p2, p0, LU1/e;->d:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LU1/e;

    iget-object v0, p0, LU1/e;->c:[B

    iget-object v1, p0, LU1/e;->d:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    invoke-direct {p1, v0, v1, p2}, LU1/e;-><init>([BLcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LU1/e;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LU1/e;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LU1/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LU1/e;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p1, Lz1/g;->a:Lz1/g;

    iget-object v1, p0, LU1/e;->c:[B

    invoke-virtual {p1, v1}, Lz1/g;->b([B)[F

    move-result-object p1

    sget-object v1, Lt2/C;->a:LA2/e;

    sget-object v1, Ly2/o;->a:Lu2/d;

    new-instance v3, LU1/d;

    iget-object v4, p0, LU1/e;->d:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    const/4 v5, 0x0

    invoke-direct {v3, v4, p1, v5}, LU1/d;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;[FLb2/d;)V

    iput v2, p0, LU1/e;->b:I

    invoke-static {v1, v3, p0}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
