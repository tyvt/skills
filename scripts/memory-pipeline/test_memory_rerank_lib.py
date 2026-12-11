import unittest

from memory_rerank_lib import (
    normalize_find_stdout,
    parse_uris_from_find_text,
    path_bonus,
    sort_key_baseline_rank,
    token_overlap_bonus,
)

SAMPLE_WRAP = """noise cmd ov find -u viking://x
3 results Ranked by relevance
viking://user/default/memories/entities/bug_root_cause/foo-
    bar.md score 0.5
"""


class TestParse(unittest.TestCase):
    def test_wrap_uri_join(self):
        t = normalize_find_stdout(SAMPLE_WRAP)
        uris = parse_uris_from_find_text(t)
        self.assertEqual(len(uris), 1)
        self.assertTrue(uris[0].endswith("foo-bar.md"))

    def test_sort_key_improves_with_path_bonus(self):
        sk1 = sort_key_baseline_rank(25, 0.0, 0.0)
        sk2 = sort_key_baseline_rank(25, 0.3, 0.1)
        self.assertLess(sk2, sk1)

    def test_path_bonus_zs_table(self):
        q = "zs-table fill-height 表格底部空白"
        cf = "src/components/zs-table/index.vue,src/assets/styles/zs-table.scss"
        self.assertGreater(path_bonus(q, cf), 0.0)


if __name__ == "__main__":
    unittest.main()
