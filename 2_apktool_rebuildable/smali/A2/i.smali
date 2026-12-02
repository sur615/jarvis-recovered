.class public abstract LA2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public b:J

.field public c:LA2/j;


# direct methods
.method public constructor <init>(JLA2/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LA2/i;->b:J

    iput-object p3, p0, LA2/i;->c:LA2/j;

    return-void
.end method
