.class public final LD/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/os/Bundle;

.field public b:Landroidx/core/graphics/drawable/IconCompat;

.field public final c:Z

.field public final d:Z

.field public final e:Ljava/lang/CharSequence;

.field public final f:Landroid/app/PendingIntent;


# direct methods
.method public constructor <init>(Landroid/app/PendingIntent;)V
    .locals 3

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, p0, LD/j;->d:Z

    const/4 v2, 0x0

    iput-object v2, p0, LD/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    const-string v2, "Stop"

    invoke-static {v2}, LD/f;->d(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v2

    iput-object v2, p0, LD/j;->e:Ljava/lang/CharSequence;

    iput-object p1, p0, LD/j;->f:Landroid/app/PendingIntent;

    iput-object v0, p0, LD/j;->a:Landroid/os/Bundle;

    iput-boolean v1, p0, LD/j;->c:Z

    iput-boolean v1, p0, LD/j;->d:Z

    return-void
.end method
