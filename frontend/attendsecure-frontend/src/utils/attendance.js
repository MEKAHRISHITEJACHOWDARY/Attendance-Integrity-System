// { subjectId: { present, total, subjectName } } from a list of attendance records.
export function bySubject(records) {
    const totals = {};
    for (const r of records ?? []) {
        const t = totals[r.subjectId] ?? (totals[r.subjectId] = { present: 0, total: 0, subjectName: r.subjectName });
        t.total += 1;
        if (r.status === "PRESENT") t.present += 1;
    }
    return totals;
}

export const statusWord = (status) => (status === "PRESENT" ? "present" : "absent");
