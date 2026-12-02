.class public final LR1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lh/i;


# direct methods
.method public synthetic constructor <init>(Lh/i;I)V
    .locals 0

    iput p2, p0, LR1/h;->b:I

    iput-object p1, p0, LR1/h;->c:Lh/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Landroid/text/Editable;)V
    .locals 0

    return-void
.end method

.method private final b(Landroid/text/Editable;)V
    .locals 0

    return-void
.end method

.method private final c(IIILjava/lang/CharSequence;)V
    .locals 0

    return-void
.end method

.method private final d(IIILjava/lang/CharSequence;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    iget p1, p0, LR1/h;->b:I

    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    iget p1, p0, LR1/h;->b:I

    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    iget-object p2, p0, LR1/h;->c:Lh/i;

    iget p3, p0, LR1/h;->b:I

    packed-switch p3, :pswitch_data_0

    sget p1, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->E:I

    check-cast p2, Lcom/jarvis/assistant/ui/settings/PersonaActivity;

    invoke-virtual {p2}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->z()V

    return-void

    :pswitch_0
    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    :cond_0
    const-string p1, ""

    :cond_1
    check-cast p2, Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iput-object p1, p2, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->G:Ljava/lang/String;

    invoke-virtual {p2}, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->v()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
