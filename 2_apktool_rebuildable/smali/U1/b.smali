.class public final synthetic LU1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;I)V
    .locals 0

    iput p2, p0, LU1/b;->b:I

    iput-object p1, p0, LU1/b;->c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LX1/j;->a:LX1/j;

    iget-object v1, p0, LU1/b;->c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    const-string v2, "pcmChunk"

    iget v3, p0, LU1/b;->b:I

    check-cast p1, [B

    packed-switch v3, :pswitch_data_0

    sget v3, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->M:I

    invoke-static {v2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->K:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v1, p1}, Ljava/io/OutputStream;->write([B)V

    return-object v0

    :pswitch_0
    sget v3, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->M:I

    invoke-static {v2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->K:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v1, p1}, Ljava/io/OutputStream;->write([B)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
