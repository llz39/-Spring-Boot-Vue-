import { useRouter } from "vue-router";
import { ref } from "vue";
interface ButtonItem {
  id: number;
  text: string;
  clickHandler: () => void;
}

export default function useButtons() {
  const router = useRouter();

  const buttons = ref<ButtonItem[]>([
    {
      id: 1,
      text: "全部作品",
      clickHandler: () => router.push("/all"),
    },
    {
      id: 2,
      text: "排行",
      clickHandler: () => {
        router.push("/all");
      },
    },
    {
      id: 3,
      text: "完本",
      clickHandler: () => {
        router.push("/all");
      },
    },
    {
      id: 4,
      text: "免费",
      clickHandler: () => {
        router.push("/all");
      },
    },
    {
      id: 5,
      text: "作家专区",
      clickHandler: () => {
        router.push("/all");
      },
    },
    {
      id: 6,
      text: "搜索",
      clickHandler: () => {
        router.push("/all");
      },
    },
    {
      id: 7,
      text: "女生网",
      clickHandler: () => {
        router.push("/all");
      },
    },
  ]);

  return { buttons };
}
