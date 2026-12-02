.class public final synthetic LO1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LO1/c;


# direct methods
.method public synthetic constructor <init>(LO1/c;I)V
    .locals 0

    iput p2, p0, LO1/a;->b:I

    iput-object p1, p0, LO1/a;->c:LO1/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    iget p1, p0, LO1/a;->b:I

    packed-switch p1, :pswitch_data_0

    invoke-static {p2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p0, LO1/a;->c:LO1/c;

    invoke-virtual {p1, p2}, LO1/c;->d(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :pswitch_0
    invoke-static {p2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p0, LO1/a;->c:LO1/c;

    invoke-virtual {p1, p2}, LO1/c;->d(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
