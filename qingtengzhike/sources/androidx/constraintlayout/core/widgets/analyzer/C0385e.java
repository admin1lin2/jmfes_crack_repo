package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import p106p.InterfaceC3253a;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.e */
/* loaded from: classes.dex */
class C0385e extends DependencyNode {

    /* renamed from: m */
    public int f1872m;

    public C0385e(WidgetRun widgetRun) {
        super(widgetRun);
        this.f1824e = widgetRun instanceof C0390j ? DependencyNode.Type.HORIZONTAL_DIMENSION : DependencyNode.Type.VERTICAL_DIMENSION;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
    /* renamed from: d */
    public void mo1810d(int i6) {
        if (this.f1829j) {
            return;
        }
        this.f1829j = true;
        this.f1826g = i6;
        for (InterfaceC3253a interfaceC3253a : this.f1830k) {
            interfaceC3253a.mo1807a(interfaceC3253a);
        }
    }
}
