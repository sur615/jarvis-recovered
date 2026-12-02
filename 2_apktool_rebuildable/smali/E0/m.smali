.class public final LE0/m;
.super LE0/f;
.source "SourceFile"


# instance fields
.field public final synthetic a:LE0/o;


# direct methods
.method public constructor <init>(LE0/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LE0/m;->a:LE0/o;

    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public final c(Landroid/view/View;I)V
    .locals 0

    const/4 p1, 0x5

    if-ne p2, p1, :cond_0

    iget-object p1, p0, LE0/m;->a:LE0/o;

    invoke-virtual {p1}, LE0/o;->cancel()V

    :cond_0
    return-void
.end method
